package defpackage;

import android.content.Context;
import android.view.View;
public final class rr9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ((tr9) view).d((jl0) becVar.H, (qr9) becVar.I, becVar.s);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        tr9 tr9Var = new tr9(context, rtbVar);
        tr9Var.setBackground(new dm9(wtb.v0(wtb.d6, rtbVar)));
        return tr9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
