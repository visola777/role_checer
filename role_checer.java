import java.util.*;

public class LoginRole {
    public static void main(String[] args) {
        Map<String, String> users = Map.of(
            "admin", "ADMIN",
            "user", "USER"
        );

        Scanner sc = new Scanner(System.in);
        String u = sc.next();

        System.out.println(users.containsKey(u)
            ? "Role: " + users.get(u)
            : "User not found");
    }
}
