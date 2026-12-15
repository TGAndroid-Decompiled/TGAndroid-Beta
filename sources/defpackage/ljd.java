package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ljd extends sr5 {
    public final TaskCompletionSource b;

    public ljd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        hbf.a(status, null, this.b);
    }
}
