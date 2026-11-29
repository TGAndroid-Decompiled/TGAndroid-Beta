package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class jad extends ymb {
    public final xmb d;

    public jad(xmb xmbVar, da4[] da4VarArr, boolean z, int i) {
        super(da4VarArr, z, i);
        this.d = xmbVar;
    }

    @Override
    public final void c(w15 w15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(w15Var, taskCompletionSource);
    }
}
