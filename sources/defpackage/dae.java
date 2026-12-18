package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dae extends kw5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public dae(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        amf.a(status, this.b, this.c);
    }
}
