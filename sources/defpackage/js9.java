package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class js9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        ls9 ls9Var = (ls9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        lo9 lo9Var = (lo9) rfcVar.I;
        ns9 ns9Var = ls9Var.w;
        boolean z3 = true;
        if (ls9Var.a != kl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ls9Var.a = kl0Var;
        ls9Var.F = lo9Var;
        ls9Var.E = ag6.a0;
        ls9Var.c(kl0Var);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        kqb kqbVar = new kqb((TL_iv.pageBlockTable) pageBlock);
        ls9Var.G = kqbVar;
        ns9Var.setModel(kqbVar);
        LinkedHashSet linkedHashSet = ls9Var.I;
        Objects.requireNonNull(linkedHashSet);
        ns9Var.setSelectionProvider(new pl9(linkedHashSet, (byte) 9));
        ls9Var.A();
        tm9 tm9Var = ls9Var.r;
        kl0 kl0Var2 = ls9Var.a;
        if (kl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = kl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = bt9.l(richText);
                SpannableStringBuilder r = bt9.r(pageblocktable.title, null, true);
                kl0 kl0Var3 = ls9Var.a;
                if (!kl0Var3.s) {
                    kl0Var3.s = true;
                    if (r.length() != 0 && (bt9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    kl0Var3.r = z3;
                }
                tm9Var.setAutoBold(ls9Var.a.r);
                if (z2 || !String.valueOf(tm9Var.getText()).equals(l)) {
                    tm9Var.setTextSilently(ux3.m(r, tm9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    tm9Var.f();
                }
            }
        }
        ls9Var.updateColors();
        ls9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        ls9 ls9Var = new ls9(context, hvbVar);
        ls9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return ls9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
