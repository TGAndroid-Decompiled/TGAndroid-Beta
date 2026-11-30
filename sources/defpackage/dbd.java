package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dbd extends fm5 {
    public final TaskCompletionSource b;

    public dbd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        u2f.a(status, null, this.b);
    }
}
