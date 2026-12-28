package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class v05 implements r8b {
    public final TaskCompletionSource a;

    public v05(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(kc0 kc0Var) {
        int i = kc0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(kc0Var.a);
            return true;
        }
        return false;
    }
}
