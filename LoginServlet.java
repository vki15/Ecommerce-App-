import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        
        if ("admin@vickymart.com".equals(email) && "12345".equals(password)) {
            out.println("<h2>Welcome to VickyMart, " + email + "!</h2>");
        } else {
            out.println("<h3 style='color:red;'>Invalid Email or Password!</h3>");
            out.println("<a href='index.html'>Try Again</a>");
        }
    }
}