package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class v9g extends vr5 {
    public final TaskCompletionSource b;

    public v9g(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        o3i.a(status, null, this.b);
    }
}
