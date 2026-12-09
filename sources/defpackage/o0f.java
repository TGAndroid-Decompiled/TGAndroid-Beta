package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class o0f extends zcd {
    public final byte b;
    public final TaskCompletionSource c;

    public o0f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, dv5 dv5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                i9f.a(status, dv5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, w74 w74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                i9f.a(status, w74Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, w74 w74Var) {
    }

    private final void U(Status status, dv5 dv5Var) {
    }
}
