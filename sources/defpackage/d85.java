package defpackage;

import android.content.Context;
import android.view.View;
public final class d85 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        int i;
        rla rlaVar = (rla) view;
        sr2 sr2Var = htcVar.l;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        rlaVar.x.setVisibility(8);
        rlaVar.L = null;
        rlaVar.M = null;
        yg0 yg0Var = rlaVar.c;
        yg0Var.setRoundRadius(cn.M(20.0f));
        yg0Var.setImageDrawable(sr2Var);
        ai0 ai0Var = rlaVar.d;
        ai0Var.k(charSequence);
        boolean[] zArr = rlaVar.s;
        zArr[0] = false;
        rlaVar.setSubtitle(charSequence2);
        p5b p5bVar = rlaVar.e;
        if (zArr[0]) {
            i = l8c.h5;
        } else {
            i = l8c.l5;
        }
        n9c.W(p5bVar, i, rlaVar.a);
        fl2 fl2Var = rlaVar.w;
        if (fl2Var != null) {
            fl2Var.setAlpha(1.0f);
        }
        ai0Var.i(null);
        rlaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        rla rlaVar = new rla(context, false, false, h8cVar, false);
        rlaVar.setCellBackgroundVisible(false);
        return rlaVar;
    }
}
