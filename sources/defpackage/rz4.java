package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class rz4 implements fab {
    public final TaskCompletionSource a;

    public rz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override
    public final boolean a(Exception exc) {
        return false;
    }

    @Override
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i == 3 || i == 4 || i == 5) {
            this.a.trySetResult(rb0Var.a);
            return true;
        }
        return false;
    }
}
