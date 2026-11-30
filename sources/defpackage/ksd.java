package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class ksd extends oue {
    public final TaskCompletionSource b;
    public final rtd c;

    public ksd(TaskCompletionSource taskCompletionSource, rtd rtdVar) {
        this.b = taskCompletionSource;
        this.c = rtdVar;
    }

    @Override
    public final void t(jde jdeVar) {
        u2f.a(jdeVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
