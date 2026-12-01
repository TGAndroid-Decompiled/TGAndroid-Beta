package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class dvd extends gxe {
    public final TaskCompletionSource b;
    public final kwd c;

    public dvd(TaskCompletionSource taskCompletionSource, kwd kwdVar) {
        this.b = taskCompletionSource;
        this.c = kwdVar;
    }

    @Override
    public final void t(cge cgeVar) {
        n5f.a(cgeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
