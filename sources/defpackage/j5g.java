package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class j5g extends j3g {
    public final byte c;
    public final TaskCompletionSource d;

    public j5g(hf4 hf4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, jn7 jn7Var) {
        switch (this.c) {
            case 0:
                wzh.b(status, jn7Var, this.d);
                return;
            default:
                super.T(status, jn7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, ln7 ln7Var) {
        switch (this.c) {
            case 1:
                wzh.b(status, ln7Var, this.d);
                return;
            default:
                super.V(status, ln7Var);
                return;
        }
    }
}
