package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gtd extends frd {
    public final byte c;
    public final TaskCompletionSource d;

    public gtd(di4 di4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override
    public final void T(Status status, et7 et7Var) {
        switch (this.c) {
            case 0:
                amf.b(status, et7Var, this.d);
                return;
            default:
                super.T(status, et7Var);
                return;
        }
    }

    @Override
    public final void V(Status status, gt7 gt7Var) {
        switch (this.c) {
            case 1:
                amf.b(status, gt7Var, this.d);
                return;
            default:
                super.V(status, gt7Var);
                return;
        }
    }
}
