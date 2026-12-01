package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class pq9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        rq9 rq9Var = (rq9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        qm9 qm9Var = (qm9) hdcVar.I;
        tq9 tq9Var = rq9Var.w;
        boolean z3 = true;
        if (rq9Var.a != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        rq9Var.a = xk0Var;
        rq9Var.F = qm9Var;
        rq9Var.E = ue6.a0;
        rq9Var.c(xk0Var);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        eob eobVar = new eob((TL_iv.pageBlockTable) pageBlock);
        rq9Var.G = eobVar;
        tq9Var.setModel(eobVar);
        LinkedHashSet linkedHashSet = rq9Var.I;
        Objects.requireNonNull(linkedHashSet);
        tq9Var.setSelectionProvider(new tj9(linkedHashSet, (byte) 9));
        rq9Var.A();
        xk9 xk9Var = rq9Var.r;
        xk0 xk0Var2 = rq9Var.a;
        if (xk0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = xk0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = gr9.l(richText);
                SpannableStringBuilder r = gr9.r(pageblocktable.title, null, true);
                xk0 xk0Var3 = rq9Var.a;
                if (!xk0Var3.s) {
                    xk0Var3.s = true;
                    if (r.length() != 0 && (gr9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    xk0Var3.r = z3;
                }
                xk9Var.setAutoBold(rq9Var.a.r);
                if (z2 || !String.valueOf(xk9Var.getText()).equals(l)) {
                    xk9Var.setTextSilently(yw3.m(r, xk9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    xk9Var.f();
                }
            }
        }
        rq9Var.updateColors();
        rq9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        rq9 rq9Var = new rq9(context, atbVar);
        rq9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return rq9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
