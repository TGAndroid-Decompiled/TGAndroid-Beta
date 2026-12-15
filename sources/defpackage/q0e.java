package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class q0e extends s2f {
    public final TaskCompletionSource b;
    public final y1e c;

    public q0e(TaskCompletionSource taskCompletionSource, y1e y1eVar) {
        this.b = taskCompletionSource;
        this.c = y1eVar;
    }

    @Override
    public final void t(ple pleVar) {
        fbf.a(pleVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
