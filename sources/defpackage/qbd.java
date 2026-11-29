package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qbd extends an5 {
    public final TaskCompletionSource b;

    public qbd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        g3f.a(status, null, this.b);
    }
}
