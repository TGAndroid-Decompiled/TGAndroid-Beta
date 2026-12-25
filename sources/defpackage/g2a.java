package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class g2a extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        i2a i2aVar = (i2a) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        hy9 hy9Var = (hy9) yrcVar.I;
        k2a k2aVar = i2aVar.w;
        boolean z3 = true;
        if (i2aVar.a != mn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        i2aVar.a = mn0Var;
        i2aVar.I = hy9Var;
        i2aVar.H = uo6.a0;
        i2aVar.c(mn0Var);
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        f2c f2cVar = new f2c((TL_iv.pageBlockTable) pageBlock);
        i2aVar.J = f2cVar;
        k2aVar.setModel(f2cVar);
        LinkedHashSet linkedHashSet = i2aVar.L;
        Objects.requireNonNull(linkedHashSet);
        k2aVar.setSelectionProvider(new zj9(linkedHashSet, (byte) 13));
        i2aVar.A();
        pw9 pw9Var = i2aVar.r;
        mn0 mn0Var2 = i2aVar.a;
        if (mn0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = mn0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = x2a.l(richText);
                SpannableStringBuilder r = x2a.r(pageblocktable.title, null, true);
                mn0 mn0Var3 = i2aVar.a;
                if (!mn0Var3.s) {
                    mn0Var3.s = true;
                    if (r.length() != 0 && (x2a.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    mn0Var3.r = z3;
                }
                pw9Var.setAutoBold(i2aVar.a.r);
                if (z2 || !String.valueOf(pw9Var.getText()).equals(l)) {
                    pw9Var.setTextSilently(s24.m(r, pw9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    pw9Var.f();
                }
            }
        }
        i2aVar.updateColors();
        i2aVar.x.requestLayout();
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        i2a i2aVar = new i2a(context, z6cVar);
        i2aVar.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return i2aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
