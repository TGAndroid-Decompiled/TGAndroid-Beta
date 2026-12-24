package defpackage;

import android.content.Context;
import android.view.View;
public final class b35 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        int i;
        aea aeaVar = (aea) view;
        jp2 jp2Var = ykcVar.l;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        aeaVar.x.setVisibility(8);
        aeaVar.I = null;
        aeaVar.J = null;
        mf0 mf0Var = aeaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(jp2Var);
        og0 og0Var = aeaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = aeaVar.s;
        zArr[0] = false;
        aeaVar.setSubtitle(charSequence2);
        xxa xxaVar = aeaVar.e;
        if (zArr[0]) {
            i = p0c.h5;
        } else {
            i = p0c.l5;
        }
        r1c.W(xxaVar, i, aeaVar.a);
        yi2 yi2Var = aeaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        aeaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        aea aeaVar = new aea(context, false, false, k0cVar, false);
        aeaVar.setCellBackgroundVisible(false);
        return aeaVar;
    }
}
