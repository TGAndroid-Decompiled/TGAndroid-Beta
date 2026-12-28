package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class st9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        ut9 ut9Var = (ut9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        up9 up9Var = (up9) d3fVar.I;
        wt9 wt9Var = ut9Var.w;
        boolean z3 = true;
        if (ut9Var.a != nm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ut9Var.a = nm0Var;
        ut9Var.I = up9Var;
        ut9Var.H = ki6.a0;
        ut9Var.c(nm0Var);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        hee heeVar = new hee((TL_iv.pageBlockTable) pageBlock);
        ut9Var.J = heeVar;
        wt9Var.setModel(heeVar);
        LinkedHashSet linkedHashSet = ut9Var.L;
        Objects.requireNonNull(linkedHashSet);
        wt9Var.setSelectionProvider(new tb9(linkedHashSet, (byte) 13));
        ut9Var.A();
        do9 do9Var = ut9Var.r;
        nm0 nm0Var2 = ut9Var.a;
        if (nm0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = nm0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = ju9.l(richText);
                SpannableStringBuilder r = ju9.r(pageblocktable.title, null, true);
                nm0 nm0Var3 = ut9Var.a;
                if (!nm0Var3.s) {
                    nm0Var3.s = true;
                    if (r.length() != 0 && (ju9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    nm0Var3.r = z3;
                }
                do9Var.setAutoBold(ut9Var.a.r);
                if (z2 || !String.valueOf(do9Var.getText()).equals(l)) {
                    do9Var.setTextSilently(nz3.m(r, do9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    do9Var.f();
                }
            }
        }
        ut9Var.updateColors();
        ut9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        ut9 ut9Var = new ut9(context, wieVar);
        ut9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        return ut9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
