package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class f0e extends q2f {
    public final TaskCompletionSource b;

    public f0e(TaskCompletionSource taskCompletionSource) {
        this.b = taskCompletionSource;
    }

    @Override
    public final void t(nle nleVar) {
        dbf.a(nleVar.a, Boolean.TRUE, this.b);
    }

    @Override
    public final void zze() {
    }
}
