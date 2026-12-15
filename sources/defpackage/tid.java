package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tid extends tgd {
    public final byte c;
    public final TaskCompletionSource d;

    public tid(qe4 qe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, nn7 nn7Var) {
        switch (this.c) {
            case 0:
                hbf.b(status, nn7Var, this.d);
                return;
            default:
                super.T(status, nn7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, pn7 pn7Var) {
        switch (this.c) {
            case 1:
                hbf.b(status, pn7Var, this.d);
                return;
            default:
                super.V(status, pn7Var);
                return;
        }
    }
}
