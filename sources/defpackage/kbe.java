package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kbe extends nx5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public kbe(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        fnf.a(status, this.b, this.c);
    }
}
