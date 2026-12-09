package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class j9f {
    public static final Object a(Task task, zv5 zv5Var) {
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
        gc1 gc1Var = new gc1(1, ize.a(zv5Var));
        gc1Var.s();
        task.addOnCompleteListener(xq3.b, new wl8(gc1Var, (byte) 22));
        return gc1Var.q();
    }
}
