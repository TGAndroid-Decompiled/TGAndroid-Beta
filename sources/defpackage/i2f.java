package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class i2f extends ted {
    public final byte b;
    public final TaskCompletionSource c;

    public i2f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void P(Status status, zv5 zv5Var) {
        switch (this.b) {
            case 0:
                return;
            default:
                status.getClass();
                dbf.a(status, zv5Var, this.c);
                return;
        }
    }

    @Override
    public final void f(Status status, l84 l84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                dbf.a(status, l84Var, this.c);
                return;
            default:
                return;
        }
    }

    private final void T(Status status, l84 l84Var) {
    }

    private final void U(Status status, zv5 zv5Var) {
    }
}
