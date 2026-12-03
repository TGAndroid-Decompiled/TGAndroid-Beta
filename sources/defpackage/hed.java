package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hed extends hcd {
    public final byte c;
    public final TaskCompletionSource d;

    public hed(id4 id4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, zk7 zk7Var) {
        switch (this.c) {
            case 0:
                p6f.b(status, zk7Var, this.d);
                return;
            default:
                super.T(status, zk7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, bl7 bl7Var) {
        switch (this.c) {
            case 1:
                p6f.b(status, bl7Var, this.d);
                return;
            default:
                super.V(status, bl7Var);
                return;
        }
    }
}
