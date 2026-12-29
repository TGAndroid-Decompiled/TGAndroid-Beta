package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bqg extends vr5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public bqg(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        o3i.a(status, this.b, this.c);
    }
}
