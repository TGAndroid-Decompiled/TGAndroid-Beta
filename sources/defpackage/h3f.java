package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class h3f {
    public static final Object a(Task task, hs5 hs5Var) {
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
        xb1 xb1Var = new xb1(1, hte.a(hs5Var));
        xb1Var.s();
        task.addOnCompleteListener(up3.b, new n33(xb1Var));
        return xb1Var.q();
    }
}
