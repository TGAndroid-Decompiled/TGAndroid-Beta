package defpackage;

import android.content.Context;
import android.view.View;
public final class o25 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        int i;
        zba zbaVar = (zba) view;
        lp2 lp2Var = zhcVar.l;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        zbaVar.x.setVisibility(8);
        zbaVar.I = null;
        zbaVar.J = null;
        mf0 mf0Var = zbaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = zbaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = zbaVar.s;
        zArr[0] = false;
        zbaVar.setSubtitle(charSequence2);
        sva svaVar = zbaVar.e;
        if (zArr[0]) {
            i = vxb.h5;
        } else {
            i = vxb.l5;
        }
        xyb.W(svaVar, i, zbaVar.a);
        yi2 yi2Var = zbaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        zbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        zba zbaVar = new zba(context, false, false, rxbVar, false);
        zbaVar.setCellBackgroundVisible(false);
        return zbaVar;
    }
}
