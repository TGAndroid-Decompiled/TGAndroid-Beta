package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class pt9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        rt9 rt9Var = (rt9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        rp9 rp9Var = (rp9) sgcVar.I;
        tt9 tt9Var = rt9Var.w;
        boolean z3 = true;
        if (rt9Var.a != vl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        rt9Var.a = vl0Var;
        rt9Var.F = rp9Var;
        rt9Var.E = kh6.a0;
        rt9Var.c(vl0Var);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        orb orbVar = new orb((TL_iv.pageBlockTable) pageBlock);
        rt9Var.G = orbVar;
        tt9Var.setModel(orbVar);
        LinkedHashSet linkedHashSet = rt9Var.I;
        Objects.requireNonNull(linkedHashSet);
        tt9Var.setSelectionProvider(new qj9(linkedHashSet, (byte) 10));
        rt9Var.A();
        yn9 yn9Var = rt9Var.r;
        vl0 vl0Var2 = rt9Var.a;
        if (vl0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = vl0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = hu9.l(richText);
                SpannableStringBuilder r = hu9.r(pageblocktable.title, null, true);
                vl0 vl0Var3 = rt9Var.a;
                if (!vl0Var3.s) {
                    vl0Var3.s = true;
                    if (r.length() != 0 && (hu9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    vl0Var3.r = z3;
                }
                yn9Var.setAutoBold(rt9Var.a.r);
                if (z2 || !String.valueOf(yn9Var.getText()).equals(l)) {
                    yn9Var.setTextSilently(dy3.m(r, yn9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    yn9Var.f();
                }
            }
        }
        rt9Var.updateColors();
        rt9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        rt9 rt9Var = new rt9(context, iwbVar);
        rt9Var.setBackground(new po9(nwb.w0(nwb.d6, iwbVar)));
        return rt9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
