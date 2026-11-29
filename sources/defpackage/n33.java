package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class n33 implements o33, OnCompleteListener {
    public final xb1 a;

    public n33(xb1 xb1Var) {
        this.a = xb1Var;
    }

    @Override
    public final void a(Object obj) {
        b23 b23Var = (b23) obj;
        b23Var.getClass();
        xb1 xb1Var = this.a;
        if (xb1Var.r() instanceof xo7) {
            xb1Var.resumeWith(new ah9(b23Var));
        }
    }

    @Override
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        xb1 xb1Var = this.a;
        if (exception == null) {
            if (task.isCanceled()) {
                xb1Var.m(null);
                return;
            } else {
                xb1Var.resumeWith(task.getResult());
                return;
            }
        }
        xb1Var.resumeWith(new ah9(exception));
    }

    @Override
    public final void onResult(Object obj) {
        j23 j23Var = (j23) obj;
        j23Var.getClass();
        xb1 xb1Var = this.a;
        if (xb1Var.r() instanceof xo7) {
            xb1Var.resumeWith(j23Var);
        }
    }
}
