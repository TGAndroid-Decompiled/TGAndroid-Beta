package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
public final class rp9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        tp9 tp9Var = (tp9) view;
        hm0 hm0Var = (hm0) affVar.H;
        wl9 wl9Var = (wl9) affVar.I;
        vp9 vp9Var = tp9Var.w;
        boolean z3 = true;
        if (tp9Var.a != hm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        tp9Var.a = hm0Var;
        tp9Var.I = wl9Var;
        tp9Var.H = rf6.a0;
        tp9Var.c(hm0Var);
        wjc wjcVar = hm0Var.b;
        if (!(wjcVar instanceof slc)) {
            return;
        }
        gqe gqeVar = new gqe((slc) wjcVar);
        tp9Var.J = gqeVar;
        vp9Var.setModel(gqeVar);
        LinkedHashSet linkedHashSet = tp9Var.L;
        Objects.requireNonNull(linkedHashSet);
        vp9Var.setSelectionProvider(new s09(linkedHashSet, (byte) 19));
        tp9Var.A();
        gk9 gk9Var = tp9Var.r;
        hm0 hm0Var2 = tp9Var.a;
        if (hm0Var2 != null) {
            wjc wjcVar2 = hm0Var2.b;
            if (wjcVar2 instanceof slc) {
                slc slcVar = (slc) wjcVar2;
                urc urcVar = slcVar.title;
                if (urcVar == null) {
                    urcVar = new urc();
                    slcVar.title = urcVar;
                }
                String l = eq9.l(urcVar);
                SpannableStringBuilder r = eq9.r(slcVar.title, null, true);
                hm0 hm0Var3 = tp9Var.a;
                if (!hm0Var3.s) {
                    hm0Var3.s = true;
                    if (r.length() != 0 && (eq9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    hm0Var3.r = z3;
                }
                gk9Var.setAutoBold(tp9Var.a.r);
                if (z2 || !String.valueOf(gk9Var.getText()).equals(l)) {
                    gk9Var.setTextSilently(wx3.m(r, gk9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    gk9Var.f();
                }
            }
        }
        tp9Var.updateColors();
        tp9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        tp9 tp9Var = new tp9(context, wueVar);
        tp9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        return tp9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
