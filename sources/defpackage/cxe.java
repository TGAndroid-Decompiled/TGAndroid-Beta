package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class cxe extends n9d {
    public final byte b;
    public final TaskCompletionSource c;

    public cxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, ps5 ps5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                r5f.a(status, ps5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, t64 t64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                r5f.a(status, t64Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, t64 t64Var) {
    }

    private final void U(Status status, ps5 ps5Var) {
    }
}
