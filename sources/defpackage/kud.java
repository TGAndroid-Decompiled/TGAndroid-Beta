package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kud extends ksd {
    public final byte c;
    public final TaskCompletionSource d;

    public kud(fj4 fj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, cu7 cu7Var) {
        switch (this.c) {
            case 0:
                fnf.b(status, cu7Var, this.d);
                return;
            default:
                super.T(status, cu7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, eu7 eu7Var) {
        switch (this.c) {
            case 1:
                fnf.b(status, eu7Var, this.d);
                return;
            default:
                super.V(status, eu7Var);
                return;
        }
    }
}
