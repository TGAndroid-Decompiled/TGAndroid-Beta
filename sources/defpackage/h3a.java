package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class h3a extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        j3a j3aVar = (j3a) view;
        nn0 nn0Var = (nn0) htcVar.H;
        jz9 jz9Var = (jz9) htcVar.I;
        l3a l3aVar = j3aVar.w;
        boolean z3 = true;
        if (j3aVar.a != nn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        j3aVar.a = nn0Var;
        j3aVar.I = jz9Var;
        j3aVar.H = xo6.a0;
        j3aVar.c(nn0Var);
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        l3c l3cVar = new l3c((TL_iv.pageBlockTable) pageBlock);
        j3aVar.J = l3cVar;
        l3aVar.setModel(l3cVar);
        LinkedHashSet linkedHashSet = j3aVar.L;
        Objects.requireNonNull(linkedHashSet);
        l3aVar.setSelectionProvider(new jk9(linkedHashSet, (byte) 14));
        j3aVar.A();
        px9 px9Var = j3aVar.r;
        nn0 nn0Var2 = j3aVar.a;
        if (nn0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = nn0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = y3a.l(richText);
                SpannableStringBuilder r = y3a.r(pageblocktable.title, null, true);
                nn0 nn0Var3 = j3aVar.a;
                if (!nn0Var3.s) {
                    nn0Var3.s = true;
                    if (r.length() != 0 && (y3a.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    nn0Var3.r = z3;
                }
                px9Var.setAutoBold(j3aVar.a.r);
                if (z2 || !String.valueOf(px9Var.getText()).equals(l)) {
                    px9Var.setTextSilently(u24.m(r, px9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    px9Var.f();
                }
            }
        }
        j3aVar.updateColors();
        j3aVar.x.requestLayout();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        j3a j3aVar = new j3a(context, h8cVar);
        j3aVar.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return j3aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
