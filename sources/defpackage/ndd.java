package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ndd extends d7d {
    public final byte b;
    public final TaskCompletionSource c;

    public ndd(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 14);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override
    public final void Q(Status status, boolean z) {
        switch (this.b) {
            case 1:
                g3f.a(status, Boolean.valueOf(z), this.c);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R(Status status, c48 c48Var) {
        switch (this.b) {
            case 0:
                int i = n80.b;
                boolean b = status.b();
                TaskCompletionSource taskCompletionSource = this.c;
                if (b) {
                    taskCompletionSource.setResult(c48Var);
                    return;
                } else {
                    taskCompletionSource.setException(gud.a(status));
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
                g3f.a(new Status(i, null, null, null), Boolean.valueOf(z), this.c);
                return;
            default:
                return;
        }
    }
}
