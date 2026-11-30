package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class htd extends jn5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public htd(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        n4f.a(status, this.b, this.c);
    }
}
