package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class qu9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        su9 su9Var = (su9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        rq9 rq9Var = (rq9) gicVar.I;
        uu9 uu9Var = su9Var.w;
        boolean z3 = true;
        if (su9Var.a != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        su9Var.a = wl0Var;
        su9Var.F = rq9Var;
        su9Var.E = hi6.a0;
        su9Var.c(wl0Var);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        dtb dtbVar = new dtb((TL_iv.pageBlockTable) pageBlock);
        su9Var.G = dtbVar;
        uu9Var.setModel(dtbVar);
        LinkedHashSet linkedHashSet = su9Var.I;
        Objects.requireNonNull(linkedHashSet);
        uu9Var.setSelectionProvider(new tn9(linkedHashSet, (byte) 9));
        su9Var.A();
        yo9 yo9Var = su9Var.r;
        wl0 wl0Var2 = su9Var.a;
        if (wl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = wl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = hv9.l(richText);
                SpannableStringBuilder r = hv9.r(pageblocktable.title, null, true);
                wl0 wl0Var3 = su9Var.a;
                if (!wl0Var3.s) {
                    wl0Var3.s = true;
                    if (r.length() != 0 && (hv9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    wl0Var3.r = z3;
                }
                yo9Var.setAutoBold(su9Var.a.r);
                if (z2 || !String.valueOf(yo9Var.getText()).equals(l)) {
                    yo9Var.setTextSilently(qy3.m(r, yo9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    yo9Var.f();
                }
            }
        }
        su9Var.updateColors();
        su9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        su9 su9Var = new su9(context, yxbVar);
        su9Var.setBackground(new qp9(cyb.u0(cyb.X5, yxbVar)));
        return su9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
