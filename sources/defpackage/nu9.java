package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class nu9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        pu9 pu9Var = (pu9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        oq9 oq9Var = (oq9) zhcVar.I;
        ru9 ru9Var = pu9Var.w;
        boolean z3 = true;
        if (pu9Var.a != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        pu9Var.a = wl0Var;
        pu9Var.F = oq9Var;
        pu9Var.E = fi6.a0;
        pu9Var.c(wl0Var);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        wsb wsbVar = new wsb((TL_iv.pageBlockTable) pageBlock);
        pu9Var.G = wsbVar;
        ru9Var.setModel(wsbVar);
        LinkedHashSet linkedHashSet = pu9Var.I;
        Objects.requireNonNull(linkedHashSet);
        ru9Var.setSelectionProvider(new qn9(linkedHashSet, (byte) 9));
        pu9Var.A();
        vo9 vo9Var = pu9Var.r;
        wl0 wl0Var2 = pu9Var.a;
        if (wl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = wl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = ev9.l(richText);
                SpannableStringBuilder r = ev9.r(pageblocktable.title, null, true);
                wl0 wl0Var3 = pu9Var.a;
                if (!wl0Var3.s) {
                    wl0Var3.s = true;
                    if (r.length() != 0 && (ev9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    wl0Var3.r = z3;
                }
                vo9Var.setAutoBold(pu9Var.a.r);
                if (z2 || !String.valueOf(vo9Var.getText()).equals(l)) {
                    vo9Var.setTextSilently(oy3.m(r, vo9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    vo9Var.f();
                }
            }
        }
        pu9Var.updateColors();
        pu9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        pu9 pu9Var = new pu9(context, rxbVar);
        pu9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return pu9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
