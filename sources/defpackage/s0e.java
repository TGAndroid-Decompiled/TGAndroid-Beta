package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class s0e extends u2f {
    public final TaskCompletionSource b;
    public final a2e c;

    public s0e(TaskCompletionSource taskCompletionSource, a2e a2eVar) {
        this.b = taskCompletionSource;
        this.c = a2eVar;
    }

    @Override
    public final void t(rle rleVar) {
        hbf.a(rleVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
