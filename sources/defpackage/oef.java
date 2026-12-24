package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class oef {
    public static final Object a(Task task, ix5 ix5Var) {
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
        gc1 gc1Var = new gc1(1, l4f.a(ix5Var));
        gc1Var.s();
        task.addOnCompleteListener(qr3.b, new oq9(gc1Var, (byte) 10));
        return gc1Var.q();
    }
}
