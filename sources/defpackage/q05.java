package defpackage;

import android.content.Context;
import android.view.View;
public final class q05 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        int i;
        w9a w9aVar = (w9a) view;
        qo2 qo2Var = rfcVar.l;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        w9aVar.x.setVisibility(8);
        w9aVar.I = null;
        w9aVar.J = null;
        bf0 bf0Var = w9aVar.c;
        bf0Var.setRoundRadius(pl.M(20.0f));
        bf0Var.setImageDrawable(qo2Var);
        dg0 dg0Var = w9aVar.d;
        dg0Var.k(charSequence);
        boolean[] zArr = w9aVar.s;
        zArr[0] = false;
        w9aVar.setSubtitle(charSequence2);
        gta gtaVar = w9aVar.e;
        if (zArr[0]) {
            i = lvb.n5;
        } else {
            i = lvb.r5;
        }
        jwb.W(gtaVar, i, w9aVar.a);
        di2 di2Var = w9aVar.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        dg0Var.i(null);
        w9aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        w9a w9aVar = new w9a(context, false, false, hvbVar, false);
        w9aVar.setCellBackgroundVisible(false);
        return w9aVar;
    }
}
