package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class jjd extends qr5 {
    public final TaskCompletionSource b;

    public jjd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        fbf.a(status, null, this.b);
    }
}
