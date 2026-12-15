package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gid extends ggd {
    public final byte c;
    public final TaskCompletionSource d;

    public gid(ne4 ne4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, hn7 hn7Var) {
        switch (this.c) {
            case 0:
                taf.b(status, hn7Var, this.d);
                return;
            default:
                super.T(status, hn7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, jn7 jn7Var) {
        switch (this.c) {
            case 1:
                taf.b(status, jn7Var, this.d);
                return;
            default:
                super.V(status, jn7Var);
                return;
        }
    }
}
