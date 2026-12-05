package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ngd extends jp5 {
    public final TaskCompletionSource b;

    public ngd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        i8f.a(status, null, this.b);
    }
}
