import entity.Department;
import entity.Employee;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("default");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction transaction =entityManager.getTransaction();

        try {
            transaction.begin();


            Department qcDept = new Department();
            qcDept.setDeptName("QC");
            qcDept.setLocation("Faisalabad");
            entityManager.persist(qcDept);
            System.out.println("QC Department Saved! ID: " + qcDept.getId());

            Employee ali = new Employee();
//            salman.setId(6);
            ali.setFirstName("Ali");
            ali.setLastName("Khawaja");
            ali.setEmail("alikhawaja1@gmail.com");
            ali.setSalary(new BigDecimal("5000.00"));

            Department hrDept = entityManager.find(Department.class, 1);
            ali.setDept(hrDept);

            entityManager.persist(ali);
            System.out.println("SALMAN SAVED! ID: " + ali.getId());



//             code below

            TypedQuery<Employee> empByDeptQuery = entityManager.createNamedQuery("Employee.byDept", Employee.class);
            empByDeptQuery.setParameter("deptName", "HR");  // FIXED: "deptName" NOT 1!

            for (Employee employee : empByDeptQuery.getResultList()) {
                System.out.printf("ID: %d | %s %s | $%,.2f%n",
                        employee.getId(),
                        employee.getFirstName(),
                        employee.getLastName(),
                        employee.getSalary()
                );
            }


//            Native Query
//            Query countEmpById = entityManager.createNativeQuery(
//                    "SELECT COUNT(*) FROM employee e INNER JOIN department d ON e.dept_id = d.dept_id WHERE d.dept_name = :deptName"
//            );
//            countEmpById.setParameter("deptName", "HR");
//            System.out.println("There are " + countEmpById.getSingleResult() + " Java HR.");

            transaction.commit();
        } finally {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
