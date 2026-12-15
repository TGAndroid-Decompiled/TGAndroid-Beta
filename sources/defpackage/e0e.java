package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class e0e extends g2f {
    public final TaskCompletionSource b;
    public final m1e c;

    public e0e(TaskCompletionSource taskCompletionSource, m1e m1eVar) {
        this.b = taskCompletionSource;
        this.c = m1eVar;
    }

    @Override
    public final void t(dle dleVar) {
        taf.a(dleVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
