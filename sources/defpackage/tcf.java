package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tcf extends jpd {
    public final byte b;
    public final TaskCompletionSource c;

    public tcf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, x06 x06Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                amf.a(status, x06Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, jb4 jb4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                amf.a(status, jb4Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, jb4 jb4Var) {
    }

    private final void U(Status status, x06 x06Var) {
    }
}
