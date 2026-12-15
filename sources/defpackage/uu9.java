package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class uu9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        wu9 wu9Var = (wu9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        uq9 uq9Var = (uq9) kicVar.I;
        yu9 yu9Var = wu9Var.w;
        boolean z3 = true;
        if (wu9Var.a != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        wu9Var.a = wl0Var;
        wu9Var.F = uq9Var;
        wu9Var.E = ki6.a0;
        wu9Var.c(wl0Var);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        jtb jtbVar = new jtb((TL_iv.pageBlockTable) pageBlock);
        wu9Var.G = jtbVar;
        yu9Var.setModel(jtbVar);
        LinkedHashSet linkedHashSet = wu9Var.I;
        Objects.requireNonNull(linkedHashSet);
        yu9Var.setSelectionProvider(new wn9(linkedHashSet, (byte) 9));
        wu9Var.A();
        bp9 bp9Var = wu9Var.r;
        wl0 wl0Var2 = wu9Var.a;
        if (wl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = wl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = lv9.l(richText);
                SpannableStringBuilder r = lv9.r(pageblocktable.title, null, true);
                wl0 wl0Var3 = wu9Var.a;
                if (!wl0Var3.s) {
                    wl0Var3.s = true;
                    if (r.length() != 0 && (lv9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    wl0Var3.r = z3;
                }
                bp9Var.setAutoBold(wu9Var.a.r);
                if (z2 || !String.valueOf(bp9Var.getText()).equals(l)) {
                    bp9Var.setTextSilently(ry3.m(r, bp9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    bp9Var.f();
                }
            }
        }
        wu9Var.updateColors();
        wu9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        wu9 wu9Var = new wu9(context, cybVar);
        wu9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return wu9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
