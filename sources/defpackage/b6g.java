package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class b6g extends tr5 {
    public final TaskCompletionSource b;

    public b6g(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        wzh.a(status, null, this.b);
    }
}
