package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class f0f extends scd {
    public final byte b;
    public final TaskCompletionSource c;

    public f0f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, cv5 cv5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                z8f.a(status, cv5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, v74 v74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                z8f.a(status, v74Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, v74 v74Var) {
    }

    private final void U(Status status, cv5 cv5Var) {
    }
}
