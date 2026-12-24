package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class h3e extends ds5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public h3e(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        oef.a(status, this.b, this.c);
    }
}
