package defpackage;

import android.content.Context;
import android.view.View;
public final class mz4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        int i;
        w7a w7aVar = (w7a) view;
        co2 co2Var = cdcVar.l;
        CharSequence charSequence = cdcVar.m;
        CharSequence charSequence2 = cdcVar.n;
        w7aVar.x.setVisibility(8);
        w7aVar.I = null;
        w7aVar.J = null;
        ne0 ne0Var = w7aVar.c;
        ne0Var.setRoundRadius(gl.M(20.0f));
        ne0Var.setImageDrawable(co2Var);
        pf0 pf0Var = w7aVar.d;
        pf0Var.k(charSequence);
        boolean[] zArr = w7aVar.s;
        zArr[0] = false;
        w7aVar.setSubtitle(charSequence2);
        ara araVar = w7aVar.e;
        if (zArr[0]) {
            i = zsb.n5;
        } else {
            i = zsb.r5;
        }
        xtb.W(araVar, i, w7aVar.a);
        qh2 qh2Var = w7aVar.w;
        if (qh2Var != null) {
            qh2Var.setAlpha(1.0f);
        }
        pf0Var.i(null);
        w7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        w7a w7aVar = new w7a(context, false, false, vsbVar, false);
        w7aVar.setCellBackgroundVisible(false);
        return w7aVar;
    }
}
