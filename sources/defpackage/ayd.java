package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class ayd extends c0f {
    public final TaskCompletionSource b;
    public final hzd c;

    public ayd(TaskCompletionSource taskCompletionSource, hzd hzdVar) {
        this.b = taskCompletionSource;
        this.c = hzdVar;
    }

    @Override
    public final void t(zie zieVar) {
        n8f.a(zieVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
