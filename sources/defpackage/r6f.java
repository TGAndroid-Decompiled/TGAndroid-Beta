package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
public abstract class r6f {
    public static final Object a(Task task, fu5 fu5Var) {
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
        vb1 vb1Var = new vb1(1, qwe.a(fu5Var));
        vb1Var.s();
        task.addOnCompleteListener(oq3.b, new fw8(vb1Var, (byte) 18));
        return vb1Var.q();
    }
}
