package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tff extends ix5 {
    public final TaskCompletionSource b;

    public tff(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        t8h.a(status, null, this.b);
    }
}
