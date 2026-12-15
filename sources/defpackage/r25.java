package defpackage;

import android.content.Context;
import android.view.View;
public final class r25 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        int i;
        dca dcaVar = (dca) view;
        lp2 lp2Var = iicVar.l;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        dcaVar.x.setVisibility(8);
        dcaVar.I = null;
        dcaVar.J = null;
        mf0 mf0Var = dcaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = dcaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = dcaVar.s;
        zArr[0] = false;
        dcaVar.setSubtitle(charSequence2);
        wva wvaVar = dcaVar.e;
        if (zArr[0]) {
            i = eyb.h5;
        } else {
            i = eyb.l5;
        }
        gzb.W(wvaVar, i, dcaVar.a);
        yi2 yi2Var = dcaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        dcaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        dca dcaVar = new dca(context, false, false, aybVar, false);
        dcaVar.setCellBackgroundVisible(false);
        return dcaVar;
    }
}
