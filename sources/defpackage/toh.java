package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class toh extends n1g {
    public final byte b;
    public final TaskCompletionSource c;

    public toh(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, gw5 gw5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                wzh.a(status, gw5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, t84 t84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                wzh.a(status, t84Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, t84 t84Var) {
    }

    private final void U(Status status, gw5 gw5Var) {
    }
}
