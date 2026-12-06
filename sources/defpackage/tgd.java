package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tgd extends pp5 {
    public final TaskCompletionSource b;

    public tgd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        n8f.a(status, null, this.b);
    }
}
