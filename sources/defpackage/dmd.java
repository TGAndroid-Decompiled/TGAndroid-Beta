package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dmd extends dkd {
    public final byte c;
    public final TaskCompletionSource d;

    public dmd(ne4 ne4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, po7 po7Var) {
        switch (this.c) {
            case 0:
                nef.b(status, po7Var, this.d);
                return;
            default:
                super.T(status, po7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, ro7 ro7Var) {
        switch (this.c) {
            case 1:
                nef.b(status, ro7Var, this.d);
                return;
            default:
                super.V(status, ro7Var);
                return;
        }
    }
}
