package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class it9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        kt9 kt9Var = (kt9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        jp9 jp9Var = (jp9) ggcVar.I;
        mt9 mt9Var = kt9Var.w;
        boolean z3 = true;
        if (kt9Var.a != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        kt9Var.a = wl0Var;
        kt9Var.F = jp9Var;
        kt9Var.E = jh6.a0;
        kt9Var.c(wl0Var);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        krb krbVar = new krb((TL_iv.pageBlockTable) pageBlock);
        kt9Var.G = krbVar;
        mt9Var.setModel(krbVar);
        LinkedHashSet linkedHashSet = kt9Var.I;
        Objects.requireNonNull(linkedHashSet);
        mt9Var.setSelectionProvider(new hj9(linkedHashSet, (byte) 10));
        kt9Var.A();
        pn9 pn9Var = kt9Var.r;
        wl0 wl0Var2 = kt9Var.a;
        if (wl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = wl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = zt9.l(richText);
                SpannableStringBuilder r = zt9.r(pageblocktable.title, null, true);
                wl0 wl0Var3 = kt9Var.a;
                if (!wl0Var3.s) {
                    wl0Var3.s = true;
                    if (r.length() != 0 && (zt9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    wl0Var3.r = z3;
                }
                pn9Var.setAutoBold(kt9Var.a.r);
                if (z2 || !String.valueOf(pn9Var.getText()).equals(l)) {
                    pn9Var.setTextSilently(ay3.m(r, pn9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    pn9Var.f();
                }
            }
        }
        kt9Var.updateColors();
        kt9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        kt9 kt9Var = new kt9(context, ewbVar);
        kt9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return kt9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
