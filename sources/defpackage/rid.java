package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class rid extends rgd {
    public final byte c;
    public final TaskCompletionSource d;

    public rid(qe4 qe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, ln7 ln7Var) {
        switch (this.c) {
            case 0:
                fbf.b(status, ln7Var, this.d);
                return;
            default:
                super.T(status, ln7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, nn7 nn7Var) {
        switch (this.c) {
            case 1:
                fbf.b(status, nn7Var, this.d);
                return;
            default:
                super.V(status, nn7Var);
                return;
        }
    }
}
