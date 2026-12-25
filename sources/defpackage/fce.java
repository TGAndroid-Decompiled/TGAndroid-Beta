package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class fce extends fef {
    public final TaskCompletionSource b;
    public final nde c;

    public fce(TaskCompletionSource taskCompletionSource, nde ndeVar) {
        this.b = taskCompletionSource;
        this.c = ndeVar;
    }

    @Override
    public final void t(dxe dxeVar) {
        fnf.a(dxeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
