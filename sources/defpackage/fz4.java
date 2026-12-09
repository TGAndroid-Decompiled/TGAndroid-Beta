package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class fz4 implements x8b {
    public final TaskCompletionSource a;

    public fz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(qb0 qb0Var) {
        int i = qb0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(qb0Var.a);
            return true;
        }
        return false;
    }
}
