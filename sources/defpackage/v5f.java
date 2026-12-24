package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class v5f extends hid {
    public final byte b;
    public final TaskCompletionSource c;

    public v5f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, mw5 mw5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                oef.a(status, mw5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, j84 j84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                oef.a(status, j84Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, j84 j84Var) {
    }

    private final void U(Status status, mw5 mw5Var) {
    }
}
