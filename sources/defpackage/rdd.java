package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class rdd extends tpb {
    public final spb d;

    public rdd(spb spbVar, ab4[] ab4VarArr, boolean z, int i) {
        super(ab4VarArr, z, i);
        this.d = spbVar;
    }

    @Override
    public final void c(m35 m35Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(m35Var, taskCompletionSource);
    }
}
