package defpackage;

import android.content.Context;
import android.view.View;
public final class gk9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((hk9) view).i((jl0) becVar.H, (rn9) becVar.I);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        hk9 hk9Var = new hk9(i, rtbVar, context);
        hk9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return hk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
