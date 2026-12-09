package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class fgd extends jsb {
    public final isb d;

    public fgd(isb isbVar, ib4[] ib4VarArr, boolean z, int i) {
        super(ib4VarArr, z, i);
        this.d = isbVar;
    }

    @Override
    public final void c(h55 h55Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(h55Var, taskCompletionSource);
    }
}
