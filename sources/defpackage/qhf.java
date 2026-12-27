package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qhf extends dbf {
    public final byte b;
    public final TaskCompletionSource c;

    public qhf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                t8h.a(status, Boolean.valueOf(z), this.c);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R(Status status, li8 li8Var) {
        switch (this.b) {
            case 0:
                int i = fa0.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (b) {
                    taskCompletionSource.setResult(li8Var);
                    return;
                } else {
                    taskCompletionSource.setException(pyf.a(status));
                    return;
                }
            default:
                return;
        }
    }

    @Override
    public final void S(int i, boolean z) {
        switch (this.b) {
            case 1:
                t8h.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                return;
            default:
                return;
        }
    }
}
