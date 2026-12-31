package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.TextView;
public final class fua extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(int i, eua euaVar) {
        aff M = aff.M(fua.class);
        M.v = 1;
        M.A = i;
        M.H = euaVar;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        String str;
        gua guaVar = (gua) view;
        eua euaVar = (eua) affVar.H;
        int i = affVar.A;
        Integer[] numArr = new Integer[1];
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        guaVar.s = z2;
        wf0 wf0Var = guaVar.d;
        TextView textView = guaVar.e;
        u15 u15Var = guaVar.c;
        guaVar.w = euaVar;
        if (i == 0) {
            u15Var.d(null);
            u15Var.e(null);
            vwc vwcVar = euaVar.c;
            textView.setText(vwcVar.name);
            guaVar.b(80, affVar.H, vwcVar.document, true);
            wf0Var.setColorFilter(null);
            u15Var.A = ave.xi;
            str = zxa.z1(vwcVar.rarity, numArr);
        } else if (i == 1) {
            twc twcVar = euaVar.a;
            zwc zwcVar = euaVar.b;
            u15Var.d(twcVar);
            u15Var.e(zwcVar);
            u15Var.A = ave.X5;
            textView.setText(twcVar.name);
            guaVar.b(48, affVar.H, zwcVar.document, false);
            wf0Var.setColorFilter(new PorterDuffColorFilter(en2.p(twcVar.pattern_color, 64), PorterDuff.Mode.SRC_IN));
            str = zxa.z1(twcVar.rarity, numArr);
        } else if (i == 2) {
            twc twcVar2 = euaVar.a;
            zwc zwcVar2 = euaVar.b;
            u15Var.d(twcVar2);
            u15Var.e(zwcVar2);
            u15Var.A = ave.X5;
            textView.setText(zwcVar2.name);
            guaVar.b(64, affVar.H, zwcVar2.document, false);
            wf0Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            str = zxa.z1(zwcVar2.rarity, numArr);
        } else {
            str = "";
        }
        if (i == 0) {
            bwe.X(textView, ave.d5, guaVar.a);
        } else {
            bwe.q(textView);
            textView.setTextColor(-1);
        }
        guaVar.f.setText(str);
        guaVar.h = numArr[0];
        guaVar.a();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new gua(context, wueVar);
    }
}
