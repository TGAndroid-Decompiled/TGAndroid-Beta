package defpackage;

import android.content.Context;
import android.view.View;
public final class q25 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        int i;
        cca ccaVar = (cca) view;
        lp2 lp2Var = gicVar.l;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        ccaVar.x.setVisibility(8);
        ccaVar.I = null;
        ccaVar.J = null;
        mf0 mf0Var = ccaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = ccaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = ccaVar.s;
        zArr[0] = false;
        ccaVar.setSubtitle(charSequence2);
        vva vvaVar = ccaVar.e;
        if (zArr[0]) {
            i = cyb.h5;
        } else {
            i = cyb.l5;
        }
        ezb.W(vvaVar, i, ccaVar.a);
        yi2 yi2Var = ccaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        ccaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        cca ccaVar = new cca(context, false, false, yxbVar, false);
        ccaVar.setCellBackgroundVisible(false);
        return ccaVar;
    }
}
