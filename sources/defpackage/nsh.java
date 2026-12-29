package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nsh extends h5g {
    public final byte b;
    public final TaskCompletionSource c;

    public nsh(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, iw5 iw5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                o3i.a(status, iw5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, u84 u84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                o3i.a(status, u84Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, u84 u84Var) {
    }

    private final void U(Status status, iw5 iw5Var) {
    }
}
