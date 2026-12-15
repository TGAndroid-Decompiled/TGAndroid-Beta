package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class m2f extends xed {
    public final byte b;
    public final TaskCompletionSource c;

    public m2f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, cw5 cw5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                hbf.a(status, cw5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, m84 m84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                hbf.a(status, m84Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, m84 m84Var) {
    }

    private final void U(Status status, cw5 cw5Var) {
    }
}
