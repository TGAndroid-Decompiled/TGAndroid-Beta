package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class o0e extends q2f {
    public final TaskCompletionSource b;
    public final w1e c;

    public o0e(TaskCompletionSource taskCompletionSource, w1e w1eVar) {
        this.b = taskCompletionSource;
        this.c = w1eVar;
    }

    @Override
    public final void t(nle nleVar) {
        dbf.a(nleVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
