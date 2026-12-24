package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gff extends xrd {
    public final byte b;
    public final TaskCompletionSource c;

    public gff(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, e26 e26Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                nof.a(status, e26Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, pc4 pc4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                nof.a(status, pc4Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, pc4 pc4Var) {
    }

    private final void U(Status status, e26 e26Var) {
    }
}
