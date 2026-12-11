package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ehd extends sq5 {
    public final TaskCompletionSource b;

    public ehd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        z8f.a(status, null, this.b);
    }
}
