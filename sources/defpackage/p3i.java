package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class p3i {
    public static final Object a(Task task, fx5 fx5Var) {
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
        mc1 mc1Var = new mc1(1, ish.a(fx5Var));
        mc1Var.s();
        task.addOnCompleteListener(ds3.b, new whe(mc1Var, (byte) 0));
        return mc1Var.q();
    }
}
