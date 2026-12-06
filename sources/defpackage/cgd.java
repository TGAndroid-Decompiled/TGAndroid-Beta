package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class cgd extends ced {
    public final byte c;
    public final TaskCompletionSource d;

    public cgd(wd4 wd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, rl7 rl7Var) {
        switch (this.c) {
            case 0:
                n8f.b(status, rl7Var, this.d);
                return;
            default:
                super.T(status, rl7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, tl7 tl7Var) {
        switch (this.c) {
            case 1:
                n8f.b(status, tl7Var, this.d);
                return;
            default:
                super.V(status, tl7Var);
                return;
        }
    }
}
