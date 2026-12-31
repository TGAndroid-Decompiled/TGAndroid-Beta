package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class kyg extends j0i {
    public final TaskCompletionSource b;
    public final tzg c;

    public kyg(TaskCompletionSource taskCompletionSource, tzg tzgVar) {
        this.b = taskCompletionSource;
        this.c = tzgVar;
    }

    @Override
    public final void t(ijh ijhVar) {
        jci.a(ijhVar.a, null, this.b);
    }

    @Override
    public final void zze() {
        this.c.T();
    }
}
