package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class r1a extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        t1a t1aVar = (t1a) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        rx9 rx9Var = (rx9) zqcVar.I;
        v1a v1aVar = t1aVar.w;
        boolean z3 = true;
        if (t1aVar.a != mm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        t1aVar.a = mm0Var;
        t1aVar.I = rx9Var;
        t1aVar.H = on6.a0;
        t1aVar.c(mm0Var);
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        k1c k1cVar = new k1c((TL_iv.pageBlockTable) pageBlock);
        t1aVar.J = k1cVar;
        v1aVar.setModel(k1cVar);
        LinkedHashSet linkedHashSet = t1aVar.L;
        Objects.requireNonNull(linkedHashSet);
        v1aVar.setSelectionProvider(new dp9(linkedHashSet, (byte) 11));
        t1aVar.A();
        yv9 yv9Var = t1aVar.r;
        mm0 mm0Var2 = t1aVar.a;
        if (mm0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = mm0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = i2a.l(richText);
                SpannableStringBuilder r = i2a.r(pageblocktable.title, null, true);
                mm0 mm0Var3 = t1aVar.a;
                if (!mm0Var3.s) {
                    mm0Var3.s = true;
                    if (r.length() != 0 && (i2a.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    mm0Var3.r = z3;
                }
                yv9Var.setAutoBold(t1aVar.a.r);
                if (z2 || !String.valueOf(yv9Var.getText()).equals(l)) {
                    yv9Var.setTextSilently(m14.m(r, yv9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    yv9Var.f();
                }
            }
        }
        t1aVar.updateColors();
        t1aVar.x.requestLayout();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        t1a t1aVar = new t1a(context, f6cVar);
        t1aVar.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return t1aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
