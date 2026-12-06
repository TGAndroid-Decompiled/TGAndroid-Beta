package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class bz4 implements b8b {
    public final TaskCompletionSource a;

    public bz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(lb0 lb0Var) {
        int i = lb0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(lb0Var.a);
            return true;
        }
        return false;
    }
}
