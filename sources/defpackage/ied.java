package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ied extends icd {
    public final byte c;
    public final TaskCompletionSource d;

    public ied(jd4 jd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, al7 al7Var) {
        switch (this.c) {
            case 0:
                q6f.b(status, al7Var, this.d);
                return;
            default:
                super.T(status, al7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, cl7 cl7Var) {
        switch (this.c) {
            case 1:
                q6f.b(status, cl7Var, this.d);
                return;
            default:
                super.V(status, cl7Var);
                return;
        }
    }
}
