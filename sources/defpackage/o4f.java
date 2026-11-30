package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class o4f {
    public static final Object a(Task task, ps5 ps5Var) {
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception == null) {
                if (!task.isCanceled()) {
                    return task.getResult();
                }
                throw new CancellationException("Task " + task + " was cancelled normally.");
            }
            throw exception;
        }
        xa1 xa1Var = new xa1(1, pue.a(ps5Var));
        xa1Var.s();
        task.addOnCompleteListener(ap3.b, new r23(xa1Var));
        return xa1Var.q();
    }
}
