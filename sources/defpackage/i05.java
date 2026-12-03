package defpackage;

import android.content.Context;
import android.view.View;
public final class i05 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        int i;
        p8a p8aVar = (p8a) view;
        qo2 qo2Var = cecVar.l;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        p8aVar.x.setVisibility(8);
        p8aVar.I = null;
        p8aVar.J = null;
        bf0 bf0Var = p8aVar.c;
        bf0Var.setRoundRadius(pl.M(20.0f));
        bf0Var.setImageDrawable(qo2Var);
        dg0 dg0Var = p8aVar.d;
        dg0Var.k(charSequence);
        boolean[] zArr = p8aVar.s;
        zArr[0] = false;
        p8aVar.setSubtitle(charSequence2);
        ura uraVar = p8aVar.e;
        if (zArr[0]) {
            i = wtb.n5;
        } else {
            i = wtb.r5;
        }
        uub.W(uraVar, i, p8aVar.a);
        ei2 ei2Var = p8aVar.w;
        if (ei2Var != null) {
            ei2Var.setAlpha(1.0f);
        }
        dg0Var.i(null);
        p8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
