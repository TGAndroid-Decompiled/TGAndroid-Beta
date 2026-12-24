package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tmd extends ds5 {
    public final TaskCompletionSource b;

    public tmd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        oef.a(status, null, this.b);
    }
}
