package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class s5f {
    public static final Object a(Task task, mt5 mt5Var) {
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
        jb1 jb1Var = new jb1(1, sve.a(mt5Var));
        jb1Var.s();
        task.addOnCompleteListener(up3.b, new ac9(jb1Var, (byte) 16));
        return jb1Var.q();
    }
}
