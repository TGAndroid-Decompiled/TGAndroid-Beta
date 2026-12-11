package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class dz4 implements s8b {
    public final TaskCompletionSource a;

    public dz4(TaskCompletionSource taskCompletionSource) {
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
