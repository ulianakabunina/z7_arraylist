import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.ArrayList;

class User {
    private String name;
    private Integer age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + ", возраст " + age + " лет";
    }
}

public class Main {
    public static void main(String[] args) {

        ArrayList<User> users = new ArrayList<>(5);

        Scanner in = new Scanner(System.in);

        System.out.println("Введите имена и возраст для 5 пользователей.");

        for (int i = 1; i <= 5; i++) {
            System.out.print("Введите имя " + i + " пользователя: ");
            String name = in.nextLine();

            System.out.print("Введите возраст " + i + " пользователя: ");
            Integer age = in.nextInt();
            in.nextLine(); //очистка буфера

            users.add(new User(name, age));
        }

        Collections.sort(users, new Comparator<User>() {
            @Override
            public int compare(User user1, User user2) {
               return Integer.compare(user1.getAge(), user2.getAge());
            }
        });

         System.out.println("Список пользователей отсортированных по возрасту:");
         for(User user: users){
             System.out.println(user);
         }

    }
}