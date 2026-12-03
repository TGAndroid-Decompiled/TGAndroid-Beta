package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kvd extends ap5 {
    public final Boolean b;
    public final TaskCompletionSource c;

    public kvd(Boolean bool, TaskCompletionSource taskCompletionSource) {
        this.b = bool;
        this.c = taskCompletionSource;
    }

    @Override
    public final void T(Status status) {
        p6f.a(status, this.b, this.c);
    }
}
