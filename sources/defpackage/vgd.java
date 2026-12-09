package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vgd extends ved {
    public final byte c;
    public final TaskCompletionSource d;

    public vgd(ae4 ae4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, xm7 xm7Var) {
        switch (this.c) {
            case 0:
                i9f.b(status, xm7Var, this.d);
                return;
            default:
                super.T(status, xm7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, zm7 zm7Var) {
        switch (this.c) {
            case 1:
                i9f.b(status, zm7Var, this.d);
                return;
            default:
                super.V(status, zm7Var);
                return;
        }
    }
}
