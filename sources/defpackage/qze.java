package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qze extends acd {
    public final byte b;
    public final TaskCompletionSource c;

    public qze(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, st5 st5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                i8f.a(status, st5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, o74 o74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                i8f.a(status, o74Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, o74 o74Var) {
    }

    private final void U(Status status, st5 st5Var) {
    }
}
