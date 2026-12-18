package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class qsd extends f2c {
    public final e2c d;

    public qsd(e2c e2cVar, lf4[] lf4VarArr, boolean z, int i) {
        super(lf4VarArr, z, i);
        this.d = e2cVar;
    }

    @Override
    public final void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(oa5Var, taskCompletionSource);
    }
}
