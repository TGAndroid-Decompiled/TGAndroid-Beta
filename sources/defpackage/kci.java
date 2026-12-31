package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class kci {
    public static final Object a(Task task, vt5 vt5Var) {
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
        xb1 xb1Var = new xb1(1, c1i.a(vt5Var));
        xb1Var.s();
        task.addOnCompleteListener(nq3.b, new ina(xb1Var, (byte) 5));
        return xb1Var.q();
    }
}
