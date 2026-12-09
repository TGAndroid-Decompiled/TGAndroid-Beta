package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mhd extends tq5 {
    public final TaskCompletionSource b;

    public mhd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        i9f.a(status, null, this.b);
    }
}
