import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagementSystem {

    static class Employee {
        private int id;
        private String name;
        private String department;
        private double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        int getId() {
            return id;
        }

        double getSalary() {
            return salary;
        }

        void setSalary(double salary) {
            this.salary = salary;
        }

        void display() {
            System.out.println(id + " | " + name + " | " + department + " | " + salary);
        }
    }

    static ArrayList<Employee> empList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: displayEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateSalary(); break;
                case 5: deleteEmployee(); break;
                case 6: System.out.println("Program Ended"); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }

    static void addEmployee() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Department: ");
        String dept = sc.nextLine();

        System.out.print("Salary: ");
        double salary = sc.nextDouble();

        empList.add(new Employee(id, name, dept, salary));
        System.out.println("Employee Added");
    }

    static void displayEmployees() {
        if (empList.isEmpty()) {
            System.out.println("No Employees Found");
            return;
        }
        System.out.println("ID | Name | Department | Salary");
        for (Employee e : empList) {
            e.display();
        }
    }

    static void searchEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Employee e : empList) {
            if (e.getId() == id) {
                e.display();
                return;
            }
        }
        System.out.println("Employee Not Found");
    }

    static void updateSalary() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Employee e : empList) {
            if (e.getId() == id) {
                System.out.print("New Salary: ");
                e.setSalary(sc.nextDouble());
                System.out.println("Salary Updated");
                return;
            }
        }
        System.out.println("Employee Not Found");
    }

    static void deleteEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Employee e : empList) {
            if (e.getId() == id) {
                empList.remove(e);
                System.out.println("Employee Deleted");
                return;
            }
        }
        System.out.println("Employee Not Found");
    }
}
