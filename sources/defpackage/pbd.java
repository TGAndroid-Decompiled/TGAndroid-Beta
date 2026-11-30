package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class pbd extends unb {
    public final tnb d;

    public pbd(tnb tnbVar, l94[] l94VarArr, boolean z, int i) {
        super(l94VarArr, z, i);
        this.d = tnbVar;
    }

    @Override
    public final void c(v15 v15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(v15Var, taskCompletionSource);
    }
}
