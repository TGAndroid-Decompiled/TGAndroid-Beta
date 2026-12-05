package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
public final class e43 implements f43, OnCompleteListener {
    public final wb1 a;

    public e43(wb1 wb1Var) {
        this.a = wb1Var;
    }

    @Override
    public final void a(Object obj) {
        s23 s23Var = (s23) obj;
        s23Var.getClass();
        wb1 wb1Var = this.a;
        if (wb1Var.r() instanceof at7) {
            wb1Var.resumeWith(new xk9(s23Var));
        }
    }

    @Override
    public final void onComplete(Task task) {
        Exception exception = task.getException();
        wb1 wb1Var = this.a;
        if (exception == null) {
            if (task.isCanceled()) {
                wb1Var.m(null);
                return;
            } else {
                wb1Var.resumeWith(task.getResult());
                return;
            }
        }
        wb1Var.resumeWith(new xk9(exception));
    }

    @Override
    public final void onResult(Object obj) {
        a33 a33Var = (a33) obj;
        a33Var.getClass();
        wb1 wb1Var = this.a;
        if (wb1Var.r() instanceof at7) {
            wb1Var.resumeWith(a33Var);
        }
    }
}
