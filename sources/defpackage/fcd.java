package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class fcd extends fad {
    public final byte c;
    public final TaskCompletionSource d;

    public fcd(sb4 sb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, gj7 gj7Var) {
        switch (this.c) {
            case 0:
                n4f.b(status, gj7Var, this.d);
                return;
            default:
                super.T(status, gj7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, ij7 ij7Var) {
        switch (this.c) {
            case 1:
                n4f.b(status, ij7Var, this.d);
                return;
            default:
                super.V(status, ij7Var);
                return;
        }
    }
}
