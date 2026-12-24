package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tvd extends ttd {
    public final byte c;
    public final TaskCompletionSource d;

    public tvd(hj4 hj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, qu7 qu7Var) {
        switch (this.c) {
            case 0:
                nof.b(status, qu7Var, this.d);
                return;
            default:
                super.T(status, qu7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, su7 su7Var) {
        switch (this.c) {
            case 1:
                nof.b(status, su7Var, this.d);
                return;
            default:
                super.V(status, su7Var);
                return;
        }
    }
}
