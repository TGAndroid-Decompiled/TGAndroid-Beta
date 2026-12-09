package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class tyd extends w0f {
    public final TaskCompletionSource b;
    public final a0e c;

    public tyd(TaskCompletionSource taskCompletionSource, a0e a0eVar) {
        this.b = taskCompletionSource;
        this.c = a0eVar;
    }

    @Override
    public final void t(sje sjeVar) {
        i9f.a(sjeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
