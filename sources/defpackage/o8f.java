package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class o8f {
    public static final Object a(Task task, vu5 vu5Var) {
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
        bc1 bc1Var = new bc1(1, lye.a(vu5Var));
        bc1Var.s();
        task.addOnCompleteListener(uq3.b, new n59(bc1Var, (byte) 19));
        return bc1Var.q();
    }
}
