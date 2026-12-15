package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pid extends pgd {
    public final byte c;
    public final TaskCompletionSource d;

    public pid(pe4 pe4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, kn7 kn7Var) {
        switch (this.c) {
            case 0:
                dbf.b(status, kn7Var, this.d);
                return;
            default:
                super.T(status, kn7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, mn7 mn7Var) {
        switch (this.c) {
            case 1:
                dbf.b(status, mn7Var, this.d);
                return;
            default:
                super.V(status, mn7Var);
                return;
        }
    }
}
