package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class a3a extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        boolean z2;
        c3a c3aVar = (c3a) view;
        jn0 jn0Var = (jn0) lceVar.H;
        cz9 cz9Var = (cz9) lceVar.I;
        e3a e3aVar = c3aVar.w;
        boolean z3 = true;
        if (c3aVar.a != jn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        c3aVar.a = jn0Var;
        c3aVar.I = cz9Var;
        c3aVar.H = qo6.a0;
        c3aVar.c(jn0Var);
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        qmd qmdVar = new qmd((TL_iv.pageBlockTable) pageBlock);
        c3aVar.J = qmdVar;
        e3aVar.setModel(qmdVar);
        LinkedHashSet linkedHashSet = c3aVar.L;
        Objects.requireNonNull(linkedHashSet);
        e3aVar.setSelectionProvider(new ui9(linkedHashSet, (byte) 15));
        c3aVar.A();
        ix9 ix9Var = c3aVar.r;
        jn0 jn0Var2 = c3aVar.a;
        if (jn0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = jn0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = r3a.l(richText);
                SpannableStringBuilder r = r3a.r(pageblocktable.title, null, true);
                jn0 jn0Var3 = c3aVar.a;
                if (!jn0Var3.s) {
                    jn0Var3.s = true;
                    if (r.length() != 0 && (r3a.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    jn0Var3.r = z3;
                }
                ix9Var.setAutoBold(c3aVar.a.r);
                if (z2 || !String.valueOf(ix9Var.getText()).equals(l)) {
                    ix9Var.setTextSilently(p24.m(r, ix9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    ix9Var.f();
                }
            }
        }
        c3aVar.updateColors();
        c3aVar.x.requestLayout();
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        c3a c3aVar = new c3a(context, krdVar);
        c3aVar.setBackground(new by9(ord.u0(ord.X5, krdVar)));
        return c3aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
