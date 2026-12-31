package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class gy4 implements m3b {
    public final TaskCompletionSource a;

    public gy4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(fc0 fc0Var) {
        int i = fc0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(fc0Var.a);
            return true;
        }
        return false;
    }
}
