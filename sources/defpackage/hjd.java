package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hjd extends pr5 {
    public final TaskCompletionSource b;

    public hjd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        dbf.a(status, null, this.b);
    }
}
