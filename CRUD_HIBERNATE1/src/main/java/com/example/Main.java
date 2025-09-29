package com.example;

import com.example.dao.StudentDAO;
import com.example.model.Student;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
/**
        // CREATE
        dao.saveStudent(new Student("feryel", "safae@mail.com"));
        dao.saveStudent(new Student("mayssa", "hanae@mail.com"));

        // READ ALL
        System.out.println("All Students:");
        dao.getAllStudents().forEach(System.out::println);
**/
        // UPDATE
        Student s = dao.getStudent(1);
        if (s != null) {
            s.setEmail("feryel_updated@mail.com");
            dao.updateStudent(s);
        }

        // READ by ID
        System.out.println("Student 1: " + dao.getStudent(1));

        // DELETE
        dao.deleteStudent(4);


        // READ ALL after delete
        System.out.println("After delete:");
        dao.getAllStudents().forEach(System.out::println);

        // Close Hibernate
        com.example.util.HibernateUtil.shutdown();
    }
}
