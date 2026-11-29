package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class no9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        po9 po9Var = (po9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        pk9 pk9Var = (pk9) ebcVar.I;
        ro9 ro9Var = po9Var.w;
        boolean z3 = true;
        if (po9Var.a != ml0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        po9Var.a = ml0Var;
        po9Var.F = pk9Var;
        po9Var.E = nd6.a0;
        po9Var.c(ml0Var);
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        amb ambVar = new amb((TL_iv.pageBlockTable) pageBlock);
        po9Var.G = ambVar;
        ro9Var.setModel(ambVar);
        LinkedHashSet linkedHashSet = po9Var.I;
        Objects.requireNonNull(linkedHashSet);
        ro9Var.setSelectionProvider(new y89(linkedHashSet, (byte) 12));
        po9Var.B();
        vi9 vi9Var = po9Var.r;
        ml0 ml0Var2 = po9Var.a;
        if (ml0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = ml0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = ep9.l(richText);
                SpannableStringBuilder r = ep9.r(pageblocktable.title, null, true);
                ml0 ml0Var3 = po9Var.a;
                if (!ml0Var3.s) {
                    ml0Var3.s = true;
                    if (r.length() != 0 && (ep9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    ml0Var3.r = z3;
                }
                vi9Var.setAutoBold(po9Var.a.r);
                if (z2 || !String.valueOf(vi9Var.getText()).equals(l)) {
                    vi9Var.setTextSilently(uw3.m(r, vi9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    vi9Var.f();
                }
            }
        }
        po9Var.updateColors();
        po9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        po9 po9Var = new po9(context, wqbVar);
        po9Var.setBackground(new nj9(brb.v0(brb.d6, wqbVar)));
        return po9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
