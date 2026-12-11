package defpackage;

import android.content.Context;
import android.view.View;
public final class a25 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        int i;
        vaa vaaVar = (vaa) view;
        zo2 zo2Var = ggcVar.l;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        vaaVar.x.setVisibility(8);
        vaaVar.I = null;
        vaaVar.J = null;
        lf0 lf0Var = vaaVar.c;
        lf0Var.setRoundRadius(am.M(20.0f));
        lf0Var.setImageDrawable(zo2Var);
        ng0 ng0Var = vaaVar.d;
        ng0Var.k(charSequence);
        boolean[] zArr = vaaVar.s;
        zArr[0] = false;
        vaaVar.setSubtitle(charSequence2);
        kua kuaVar = vaaVar.e;
        if (zArr[0]) {
            i = jwb.n5;
        } else {
            i = jwb.r5;
        }
        hxb.W(kuaVar, i, vaaVar.a);
        mi2 mi2Var = vaaVar.w;
        if (mi2Var != null) {
            mi2Var.setAlpha(1.0f);
        }
        ng0Var.i(null);
        vaaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        vaa vaaVar = new vaa(context, false, false, ewbVar, false);
        vaaVar.setCellBackgroundVisible(false);
        return vaaVar;
    }
}
