package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class myd extends n0f {
    public final TaskCompletionSource b;
    public final tzd c;

    public myd(TaskCompletionSource taskCompletionSource, tzd tzdVar) {
        this.b = taskCompletionSource;
        this.c = tzdVar;
    }

    @Override
    public final void t(lje ljeVar) {
        z8f.a(ljeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
