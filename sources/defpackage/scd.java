package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class scd extends apb {
    public final zob d;

    public scd(zob zobVar, ha4[] ha4VarArr, boolean z, int i) {
        super(ha4VarArr, z, i);
        this.d = zobVar;
    }

    @Override
    public final void c(t25 t25Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(t25Var, taskCompletionSource);
    }
}
