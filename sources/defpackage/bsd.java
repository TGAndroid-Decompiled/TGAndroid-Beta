package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bsd extends an5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public bsd(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        g3f.a(status, this.b, this.c);
    }
}
