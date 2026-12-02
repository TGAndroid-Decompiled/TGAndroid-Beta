package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class my4 implements e6b {
    public final TaskCompletionSource a;

    public my4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(fb0 fb0Var) {
        int i = fb0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(fb0Var.a);
            return true;
        }
        return false;
    }
}
