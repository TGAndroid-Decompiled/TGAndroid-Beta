package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class idd extends ibd {
    public final byte c;
    public final TaskCompletionSource d;

    public idd(oc4 oc4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, hk7 hk7Var) {
        switch (this.c) {
            case 0:
                q5f.b(status, hk7Var, this.d);
                return;
            default:
                super.T(status, hk7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, jk7 jk7Var) {
        switch (this.c) {
            case 1:
                q5f.b(status, jk7Var, this.d);
                return;
            default:
                super.V(status, jk7Var);
                return;
        }
    }
}
