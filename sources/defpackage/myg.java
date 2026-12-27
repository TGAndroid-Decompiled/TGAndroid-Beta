package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class myg extends dbf {
    public final byte b;
    public final TaskCompletionSource c;

    public myg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, w16 w16Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                t8h.a(status, w16Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, ic4 ic4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                t8h.a(status, ic4Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, ic4 ic4Var) {
    }

    private final void U(Status status, w16 w16Var) {
    }
}
