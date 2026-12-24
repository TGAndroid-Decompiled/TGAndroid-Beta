package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class c4e extends d6f {
    public final TaskCompletionSource b;
    public final i5e c;

    public c4e(TaskCompletionSource taskCompletionSource, i5e i5eVar) {
        this.b = taskCompletionSource;
        this.c = i5eVar;
    }

    @Override
    public final void t(ape apeVar) {
        oef.a(apeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
