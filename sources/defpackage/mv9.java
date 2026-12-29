package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class mv9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        ov9 ov9Var = (ov9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        nr9 nr9Var = (nr9) v6fVar.I;
        qv9 qv9Var = ov9Var.w;
        boolean z3 = true;
        if (ov9Var.a != nm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ov9Var.a = nm0Var;
        ov9Var.I = nr9Var;
        ov9Var.H = fj6.a0;
        ov9Var.c(nm0Var);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        dhe dheVar = new dhe((TL_iv.pageBlockTable) pageBlock);
        ov9Var.J = dheVar;
        qv9Var.setModel(dheVar);
        LinkedHashSet linkedHashSet = ov9Var.L;
        Objects.requireNonNull(linkedHashSet);
        qv9Var.setSelectionProvider(new o79(linkedHashSet, (byte) 17));
        ov9Var.A();
        wp9 wp9Var = ov9Var.r;
        nm0 nm0Var2 = ov9Var.a;
        if (nm0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = nm0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = dw9.l(richText);
                SpannableStringBuilder r = dw9.r(pageblocktable.title, null, true);
                nm0 nm0Var3 = ov9Var.a;
                if (!nm0Var3.s) {
                    nm0Var3.s = true;
                    if (r.length() != 0 && (dw9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    nm0Var3.r = z3;
                }
                wp9Var.setAutoBold(ov9Var.a.r);
                if (z2 || !String.valueOf(wp9Var.getText()).equals(l)) {
                    wp9Var.setTextSilently(oz3.m(r, wp9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    wp9Var.f();
                }
            }
        }
        ov9Var.updateColors();
        ov9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        ov9 ov9Var = new ov9(context, uleVar);
        ov9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return ov9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
