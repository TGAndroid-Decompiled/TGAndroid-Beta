package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class pcd extends xob {
    public final wob d;

    public pcd(wob wobVar, ga4[] ga4VarArr, boolean z, int i) {
        super(ga4VarArr, z, i);
        this.d = wobVar;
    }

    @Override
    public final void c(s25 s25Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(s25Var, taskCompletionSource);
    }
}
