package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class fr9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        hr9 hr9Var = (hr9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        fn9 fn9Var = (fn9) cecVar.I;
        jr9 jr9Var = hr9Var.w;
        boolean z3 = true;
        if (hr9Var.a != kl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        hr9Var.a = kl0Var;
        hr9Var.F = fn9Var;
        hr9Var.E = qf6.a0;
        hr9Var.c(kl0Var);
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        xob xobVar = new xob((TL_iv.pageBlockTable) pageBlock);
        hr9Var.G = xobVar;
        jr9Var.setModel(xobVar);
        LinkedHashSet linkedHashSet = hr9Var.I;
        Objects.requireNonNull(linkedHashSet);
        jr9Var.setSelectionProvider(new jk9(linkedHashSet, (byte) 9));
        hr9Var.A();
        nl9 nl9Var = hr9Var.r;
        kl0 kl0Var2 = hr9Var.a;
        if (kl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = kl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = wr9.l(richText);
                SpannableStringBuilder r = wr9.r(pageblocktable.title, null, true);
                kl0 kl0Var3 = hr9Var.a;
                if (!kl0Var3.s) {
                    kl0Var3.s = true;
                    if (r.length() != 0 && (wr9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    kl0Var3.r = z3;
                }
                nl9Var.setAutoBold(hr9Var.a.r);
                if (z2 || !String.valueOf(nl9Var.getText()).equals(l)) {
                    nl9Var.setTextSilently(tx3.m(r, nl9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    nl9Var.f();
                }
            }
        }
        hr9Var.updateColors();
        hr9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        hr9 hr9Var = new hr9(context, stbVar);
        hr9Var.setBackground(new em9(wtb.v0(wtb.d6, stbVar)));
        return hr9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
