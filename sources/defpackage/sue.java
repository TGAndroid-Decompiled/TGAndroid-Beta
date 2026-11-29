package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class sue extends d7d {
    public final byte b;
    public final TaskCompletionSource c;

    public sue(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, lr5 lr5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                g3f.a(status, lr5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, r64 r64Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                g3f.a(status, r64Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, r64 r64Var) {
    }

    private final void U(Status status, lr5 lr5Var) {
    }
}
