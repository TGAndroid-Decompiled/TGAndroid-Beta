package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class oof {
    public static final Object a(Task task, c36 c36Var) {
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
        zd1 zd1Var = new zd1(1, jef.a(c36Var));
        zd1Var.s();
        task.addOnCompleteListener(jv3.b, new r39(zd1Var, (byte) 19));
        return zd1Var.q();
    }
}
