package defpackage;

import android.content.Context;
import android.view.View;
public final class a25 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        int i;
        cba cbaVar = (cba) view;
        zo2 zo2Var = sgcVar.l;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        cbaVar.x.setVisibility(8);
        cbaVar.I = null;
        cbaVar.J = null;
        lf0 lf0Var = cbaVar.c;
        lf0Var.setRoundRadius(bm.M(20.0f));
        lf0Var.setImageDrawable(zo2Var);
        ng0 ng0Var = cbaVar.d;
        ng0Var.k(charSequence);
        boolean[] zArr = cbaVar.s;
        zArr[0] = false;
        cbaVar.setSubtitle(charSequence2);
        qua quaVar = cbaVar.e;
        if (zArr[0]) {
            i = nwb.n5;
        } else {
            i = nwb.r5;
        }
        lxb.W(quaVar, i, cbaVar.a);
        mi2 mi2Var = cbaVar.w;
        if (mi2Var != null) {
            mi2Var.setAlpha(1.0f);
        }
        ng0Var.i(null);
        cbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        cba cbaVar = new cba(context, false, false, iwbVar, false);
        cbaVar.setCellBackgroundVisible(false);
        return cbaVar;
    }
}
