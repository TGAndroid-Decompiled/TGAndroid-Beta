package defpackage;

import android.content.Context;
import android.view.View;
public final class qy4 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        int i;
        w6a w6aVar = (w6a) view;
        jn2 jn2Var = accVar.l;
        CharSequence charSequence = accVar.m;
        CharSequence charSequence2 = accVar.n;
        w6aVar.x.setVisibility(8);
        w6aVar.I = null;
        w6aVar.J = null;
        de0 de0Var = w6aVar.c;
        de0Var.setRoundRadius(hl.M(20.0f));
        de0Var.setImageDrawable(jn2Var);
        ff0 ff0Var = w6aVar.d;
        ff0Var.k(charSequence);
        boolean[] zArr = w6aVar.s;
        zArr[0] = false;
        w6aVar.setSubtitle(charSequence2);
        xpa xpaVar = w6aVar.e;
        if (zArr[0]) {
            i = xrb.n5;
        } else {
            i = xrb.r5;
        }
        vsb.W(xpaVar, i, w6aVar.a);
        yg2 yg2Var = w6aVar.w;
        if (yg2Var != null) {
            yg2Var.setAlpha(1.0f);
        }
        ff0Var.i(null);
        w6aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        w6a w6aVar = new w6a(context, false, false, trbVar, false);
        w6aVar.setCellBackgroundVisible(false);
        return w6aVar;
    }
}
