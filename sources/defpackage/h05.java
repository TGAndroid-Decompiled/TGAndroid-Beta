package defpackage;

import android.content.Context;
import android.view.View;
public final class h05 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i;
        p8a p8aVar = (p8a) view;
        po2 po2Var = cecVar.l;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        p8aVar.x.setVisibility(8);
        p8aVar.I = null;
        p8aVar.J = null;
        af0 af0Var = p8aVar.c;
        af0Var.setRoundRadius(ol.M(20.0f));
        af0Var.setImageDrawable(po2Var);
        cg0 cg0Var = p8aVar.d;
        cg0Var.k(charSequence);
        boolean[] zArr = p8aVar.s;
        zArr[0] = false;
        p8aVar.setSubtitle(charSequence2);
        ura uraVar = p8aVar.e;
        if (zArr[0]) {
            i = xtb.n5;
        } else {
            i = xtb.r5;
        }
        vub.W(uraVar, i, p8aVar.a);
        di2 di2Var = p8aVar.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        cg0Var.i(null);
        p8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
