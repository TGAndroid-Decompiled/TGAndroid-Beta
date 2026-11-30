package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gue extends r6d {
    public final byte b;
    public final TaskCompletionSource c;

    public gue(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, pq5 pq5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                u2f.a(status, pq5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, w54 w54Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                u2f.a(status, w54Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, w54 w54Var) {
    }

    private final void U(Status status, pq5 pq5Var) {
    }
}
