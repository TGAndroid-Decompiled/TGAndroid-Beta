package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class d9g extends d7g {
    public final byte c;
    public final TaskCompletionSource d;

    public d9g(if4 if4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, oo7 oo7Var) {
        switch (this.c) {
            case 0:
                o3i.b(status, oo7Var, this.d);
                return;
            default:
                super.T(status, oo7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, qo7 qo7Var) {
        switch (this.c) {
            case 1:
                o3i.b(status, qo7Var, this.d);
                return;
            default:
                super.V(status, qo7Var);
                return;
        }
    }
}
