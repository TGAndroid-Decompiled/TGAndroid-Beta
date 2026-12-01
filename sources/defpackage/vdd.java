package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vdd extends go5 {
    public final TaskCompletionSource b;

    public vdd(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        n5f.a(status, null, this.b);
    }
}
