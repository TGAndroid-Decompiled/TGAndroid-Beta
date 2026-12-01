package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bxe extends m9d {
    public final byte b;
    public final TaskCompletionSource c;

    public bxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, qs5 qs5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                q5f.a(status, qs5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, u64 u64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                q5f.a(status, u64Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, u64 u64Var) {
    }

    private final void U(Status status, qs5 qs5Var) {
    }
}
