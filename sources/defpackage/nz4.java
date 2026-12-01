package defpackage;

import android.content.Context;
import android.view.View;
public final class nz4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        int i;
        z7a z7aVar = (z7a) view;
        co2 co2Var = fdcVar.l;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        z7aVar.x.setVisibility(8);
        z7aVar.I = null;
        z7aVar.J = null;
        ne0 ne0Var = z7aVar.c;
        ne0Var.setRoundRadius(gl.M(20.0f));
        ne0Var.setImageDrawable(co2Var);
        pf0 pf0Var = z7aVar.d;
        pf0Var.k(charSequence);
        boolean[] zArr = z7aVar.s;
        zArr[0] = false;
        z7aVar.setSubtitle(charSequence2);
        dra draVar = z7aVar.e;
        if (zArr[0]) {
            i = ctb.n5;
        } else {
            i = ctb.r5;
        }
        aub.W(draVar, i, z7aVar.a);
        qh2 qh2Var = z7aVar.w;
        if (qh2Var != null) {
            qh2Var.setAlpha(1.0f);
        }
        pf0Var.i(null);
        z7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        z7a z7aVar = new z7a(context, false, false, ysbVar, false);
        z7aVar.setCellBackgroundVisible(false);
        return z7aVar;
    }
}
