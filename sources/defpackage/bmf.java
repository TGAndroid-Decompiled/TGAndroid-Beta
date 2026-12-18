package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class bmf {
    public static final Object a(Task task, v16 v16Var) {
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
        ad1 ad1Var = new ad1(1, wbf.a(v16Var));
        ad1Var.s();
        task.addOnCompleteListener(cu3.b, new d99(ad1Var, (byte) 15));
        return ad1Var.q();
    }
}
