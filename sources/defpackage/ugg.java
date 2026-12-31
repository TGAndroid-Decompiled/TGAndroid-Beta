package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ugg extends teg {
    public final byte c;
    public final TaskCompletionSource d;

    public ugg(fd4 fd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, ik7 ik7Var) {
        switch (this.c) {
            case 0:
                jci.b(status, ik7Var, this.d);
                return;
            default:
                super.T(status, ik7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, kk7 kk7Var) {
        switch (this.c) {
            case 1:
                jci.b(status, kk7Var, this.d);
                return;
            default:
                super.V(status, kk7Var);
                return;
        }
    }
}
