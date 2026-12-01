package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class sx4 implements k5b {
    public final TaskCompletionSource a;

    public sx4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(sa0 sa0Var) {
        int i = sa0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(sa0Var.a);
            return true;
        }
        return false;
    }
}
