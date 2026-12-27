package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class awf extends ix5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public awf(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        t8h.a(status, this.b, this.c);
    }
}
