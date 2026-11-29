package defpackage;

import android.content.Context;
import android.view.View;
public final class ry4 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        int i;
        w5a w5aVar = (w5a) view;
        go2 go2Var = ebcVar.l;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        w5aVar.x.setVisibility(8);
        w5aVar.I = null;
        w5aVar.J = null;
        df0 df0Var = w5aVar.c;
        df0Var.setRoundRadius(hm.L(20.0f));
        df0Var.setImageDrawable(go2Var);
        fg0 fg0Var = w5aVar.d;
        fg0Var.k(charSequence);
        boolean[] zArr = w5aVar.s;
        zArr[0] = false;
        w5aVar.setSubtitle(charSequence2);
        yoa yoaVar = w5aVar.e;
        if (zArr[0]) {
            i = brb.n5;
        } else {
            i = brb.r5;
        }
        asb.W(yoaVar, i, w5aVar.a);
        vh2 vh2Var = w5aVar.w;
        if (vh2Var != null) {
            vh2Var.setAlpha(1.0f);
        }
        fg0Var.i(null);
        w5aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        w5a w5aVar = new w5a(context, false, false, wqbVar, false);
        w5aVar.setCellBackgroundVisible(false);
        return w5aVar;
    }
}
