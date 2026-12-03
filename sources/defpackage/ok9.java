package defpackage;

import android.content.Context;
import android.view.View;
public final class ok9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        pk9 pk9Var = (pk9) view;
        jl0 jl0Var = (jl0) becVar.H;
        pk9Var.a = jl0Var;
        pk9Var.F = (nk9) becVar.I;
        pk9Var.c(jl0Var);
        pk9Var.i();
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        pk9 pk9Var = new pk9(i, rtbVar, context);
        pk9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return pk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
