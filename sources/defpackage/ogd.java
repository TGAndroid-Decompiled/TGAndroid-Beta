package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ogd extends oed {
    public final byte c;
    public final TaskCompletionSource d;

    public ogd(zd4 zd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, km7 km7Var) {
        switch (this.c) {
            case 0:
                z8f.b(status, km7Var, this.d);
                return;
            default:
                super.T(status, km7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, mm7 mm7Var) {
        switch (this.c) {
            case 1:
                z8f.b(status, mm7Var, this.d);
                return;
            default:
                super.V(status, mm7Var);
                return;
        }
    }
}
