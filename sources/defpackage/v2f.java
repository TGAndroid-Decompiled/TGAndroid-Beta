package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class v2f {
    public static final Object a(Task task, mr5 mr5Var) {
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
        xa1 xa1Var = new xa1(1, use.a(mr5Var));
        xa1Var.s();
        task.addOnCompleteListener(xo3.b, new r29(xa1Var, (byte) 18));
        return xa1Var.q();
    }
}
