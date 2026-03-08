import java.util.*;
class Student{
    String name;
    String branch;
    String college;
    String sec;
    String roll;
    Student(String name,String branch,String college,String sec,String roll){
            this.name=name;
            this.branch=branch;
            this.college=college;
            this.sec=sec;
            this.roll=roll;
    }
    public void display(){
        System.out.println("name:"+name);
        System.out.println("branch:"+branch);
        System.out.println("college:"+college);
        System.out.println("section:"+sec);
        System.out.println("roll number:"+roll);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the student name:");
        String name=sc.nextLine();
        System.out.println("enter the student branch:");
        String branch=sc.nextLine();
        System.out.println("enter the student college:");
        String college=sc.nextLine();
        System.out.println("enter the student section:");
        String sec=sc.nextLine();
        System.out.println("enter the student roll number:");
        String roll=sc.nextLine();
        Student s1=new Student(name,branch,college,sec,roll);
        s1.display();
    }
 

}