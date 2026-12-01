package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class fdd extends fbd {
    public final byte c;
    public final TaskCompletionSource d;

    public fdd(nc4 nc4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, gk7 gk7Var) {
        switch (this.c) {
            case 0:
                n5f.b(status, gk7Var, this.d);
                return;
            default:
                super.T(status, gk7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, ik7 ik7Var) {
        switch (this.c) {
            case 1:
                n5f.b(status, ik7Var, this.d);
                return;
            default:
                super.V(status, ik7Var);
                return;
        }
    }
}
