package defpackage;

import android.content.Context;
import android.view.View;
public final class g05 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        int i;
        o8a o8aVar = (o8a) view;
        po2 po2Var = becVar.l;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        o8aVar.x.setVisibility(8);
        o8aVar.I = null;
        o8aVar.J = null;
        af0 af0Var = o8aVar.c;
        af0Var.setRoundRadius(ol.M(20.0f));
        af0Var.setImageDrawable(po2Var);
        cg0 cg0Var = o8aVar.d;
        cg0Var.k(charSequence);
        boolean[] zArr = o8aVar.s;
        zArr[0] = false;
        o8aVar.setSubtitle(charSequence2);
        tra traVar = o8aVar.e;
        if (zArr[0]) {
            i = wtb.n5;
        } else {
            i = wtb.r5;
        }
        uub.W(traVar, i, o8aVar.a);
        di2 di2Var = o8aVar.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        cg0Var.i(null);
        o8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        o8a o8aVar = new o8a(context, false, false, rtbVar, false);
        o8aVar.setCellBackgroundVisible(false);
        return o8aVar;
    }
}
