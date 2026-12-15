package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class ibf {
    public static final Object a(Task task, ww5 ww5Var) {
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
        jc1 jc1Var = new jc1(1, f1f.a(ww5Var));
        jc1Var.s();
        task.addOnCompleteListener(nr3.b, new a09(jc1Var, (byte) 18));
        return jc1Var.q();
    }
}
