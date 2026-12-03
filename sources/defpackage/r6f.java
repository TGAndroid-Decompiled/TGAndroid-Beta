package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class r6f {
    public static final Object a(Task task, hu5 hu5Var) {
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
        wb1 wb1Var = new wb1(1, qwe.a(hu5Var));
        wb1Var.s();
        task.addOnCompleteListener(pq3.b, new gw8(wb1Var, (byte) 18));
        return wb1Var.q();
    }
}
