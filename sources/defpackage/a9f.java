package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class a9f {
    public static final Object a(Task task, yv5 yv5Var) {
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
        gc1 gc1Var = new gc1(1, zye.a(yv5Var));
        gc1Var.s();
        task.addOnCompleteListener(wq3.b, new tf8(gc1Var, (byte) 25));
        return gc1Var.q();
    }
}
