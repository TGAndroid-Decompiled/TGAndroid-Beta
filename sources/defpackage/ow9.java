package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class ow9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        qw9 qw9Var = (qw9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        ps9 ps9Var = (ps9) ykcVar.I;
        sw9 sw9Var = qw9Var.w;
        boolean z3 = true;
        if (qw9Var.a != vl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        qw9Var.a = vl0Var;
        qw9Var.F = ps9Var;
        qw9Var.E = wi6.a0;
        qw9Var.c(vl0Var);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        pvb pvbVar = new pvb((TL_iv.pageBlockTable) pageBlock);
        qw9Var.G = pvbVar;
        sw9Var.setModel(pvbVar);
        LinkedHashSet linkedHashSet = qw9Var.I;
        Objects.requireNonNull(linkedHashSet);
        sw9Var.setSelectionProvider(new gh9(linkedHashSet, (byte) 12));
        qw9Var.A();
        wq9 wq9Var = qw9Var.r;
        vl0 vl0Var2 = qw9Var.a;
        if (vl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = vl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = fx9.l(richText);
                SpannableStringBuilder r = fx9.r(pageblocktable.title, null, true);
                vl0 vl0Var3 = qw9Var.a;
                if (!vl0Var3.s) {
                    vl0Var3.s = true;
                    if (r.length() != 0 && (fx9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    vl0Var3.r = z3;
                }
                wq9Var.setAutoBold(qw9Var.a.r);
                if (z2 || !String.valueOf(wq9Var.getText()).equals(l)) {
                    wq9Var.setTextSilently(sy3.m(r, wq9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    wq9Var.f();
                }
            }
        }
        qw9Var.updateColors();
        qw9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        qw9 qw9Var = new qw9(context, k0cVar);
        qw9Var.setBackground(new pr9(p0c.u0(p0c.X5, k0cVar)));
        return qw9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
