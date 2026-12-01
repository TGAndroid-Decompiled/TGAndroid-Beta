package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mud extends go5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public mud(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        r5f.a(status, this.b, this.c);
    }
}
