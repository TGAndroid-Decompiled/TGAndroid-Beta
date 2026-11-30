package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class r23 implements s23, OnCompleteListener {
    public final xa1 a;

    public r23(xa1 xa1Var) {
        this.a = xa1Var;
    }

    @Override
    public final void a(Object obj) {
        g13 g13Var = (g13) obj;
        g13Var.getClass();
        xa1 xa1Var = this.a;
        if (xa1Var.r() instanceof up7) {
            xa1Var.resumeWith(new xh9(g13Var));
        }
    }

    @Override
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        xa1 xa1Var = this.a;
        if (exception == null) {
            if (task.isCanceled()) {
                xa1Var.m(null);
                return;
            } else {
                xa1Var.resumeWith(task.getResult());
                return;
            }
        }
        xa1Var.resumeWith(new xh9(exception));
    }

    @Override
    public final void onResult(Object obj) {
        n13 n13Var = (n13) obj;
        n13Var.getClass();
        xa1 xa1Var = this.a;
        if (xa1Var.r() instanceof up7) {
            xa1Var.resumeWith(n13Var);
        }
    }
}
