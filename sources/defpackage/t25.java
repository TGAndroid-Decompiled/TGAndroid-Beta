package defpackage;

import android.content.Context;
import android.view.View;
public final class t25 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        int i;
        fca fcaVar = (fca) view;
        lp2 lp2Var = kicVar.l;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        fcaVar.x.setVisibility(8);
        fcaVar.I = null;
        fcaVar.J = null;
        mf0 mf0Var = fcaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = fcaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = fcaVar.s;
        zArr[0] = false;
        fcaVar.setSubtitle(charSequence2);
        yva yvaVar = fcaVar.e;
        if (zArr[0]) {
            i = gyb.h5;
        } else {
            i = gyb.l5;
        }
        izb.W(yvaVar, i, fcaVar.a);
        yi2 yi2Var = fcaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        fcaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        fca fcaVar = new fca(context, false, false, cybVar, false);
        fcaVar.setCellBackgroundVisible(false);
        return fcaVar;
    }
}
