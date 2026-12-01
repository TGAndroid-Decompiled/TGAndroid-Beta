package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class lq9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        nq9 nq9Var = (nq9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        mm9 mm9Var = (mm9) cdcVar.I;
        pq9 pq9Var = nq9Var.w;
        boolean z3 = true;
        if (nq9Var.a != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        nq9Var.a = xk0Var;
        nq9Var.F = mm9Var;
        nq9Var.E = ue6.a0;
        nq9Var.c(xk0Var);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        aob aobVar = new aob((TL_iv.pageBlockTable) pageBlock);
        nq9Var.G = aobVar;
        pq9Var.setModel(aobVar);
        LinkedHashSet linkedHashSet = nq9Var.I;
        Objects.requireNonNull(linkedHashSet);
        pq9Var.setSelectionProvider(new cg9(linkedHashSet, (byte) 10));
        nq9Var.A();
        tk9 tk9Var = nq9Var.r;
        xk0 xk0Var2 = nq9Var.a;
        if (xk0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = xk0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = cr9.l(richText);
                SpannableStringBuilder r = cr9.r(pageblocktable.title, null, true);
                xk0 xk0Var3 = nq9Var.a;
                if (!xk0Var3.s) {
                    xk0Var3.s = true;
                    if (r.length() != 0 && (cr9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    xk0Var3.r = z3;
                }
                tk9Var.setAutoBold(nq9Var.a.r);
                if (z2 || !String.valueOf(tk9Var.getText()).equals(l)) {
                    tk9Var.setTextSilently(yw3.m(r, tk9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    tk9Var.f();
                }
            }
        }
        nq9Var.updateColors();
        nq9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        nq9 nq9Var = new nq9(context, vsbVar);
        nq9Var.setBackground(new kl9(zsb.v0(zsb.d6, vsbVar)));
        return nq9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
