package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class nad extends n8d {
    public final byte c;
    public final TaskCompletionSource d;

    public nad(mb4 mb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, di7 di7Var) {
        switch (this.c) {
            case 0:
                u2f.b(status, di7Var, this.d);
                return;
            default:
                super.T(status, di7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, fi7 fi7Var) {
        switch (this.c) {
            case 1:
                u2f.b(status, fi7Var, this.d);
                return;
            default:
                super.V(status, fi7Var);
                return;
        }
    }
}
