package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class gbf {
    public static final Object a(Task task, vw5 vw5Var) {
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
        jc1 jc1Var = new jc1(1, d1f.a(vw5Var));
        jc1Var.s();
        task.addOnCompleteListener(mr3.b, new zz8(jc1Var, (byte) 18));
        return jc1Var.q();
    }
}
