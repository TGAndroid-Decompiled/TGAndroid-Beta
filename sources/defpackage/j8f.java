package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class j8f {
    public static final Object a(Task task, ou5 ou5Var) {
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
        wb1 wb1Var = new wb1(1, hye.a(ou5Var));
        wb1Var.s();
        task.addOnCompleteListener(pq3.b, new e43(wb1Var));
        return wb1Var.q();
    }
}
