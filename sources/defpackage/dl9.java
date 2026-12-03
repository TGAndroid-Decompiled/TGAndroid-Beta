package defpackage;

import android.content.Context;
import android.view.View;
public final class dl9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        el9 el9Var = (el9) view;
        jl0 jl0Var = (jl0) becVar.H;
        el9Var.a = jl0Var;
        el9Var.w = (vm9) becVar.I;
        el9Var.x = of6.a0;
        el9Var.c(jl0Var);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new el9(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
