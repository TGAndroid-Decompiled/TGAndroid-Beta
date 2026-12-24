package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class nld extends lwb {
    public final kwb d;

    public nld(kwb kwbVar, vb4[] vb4VarArr, boolean z, int i) {
        super(vb4VarArr, z, i);
        this.d = kwbVar;
    }

    @Override
    public final void c(k65 k65Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(k65Var, taskCompletionSource);
    }
}
