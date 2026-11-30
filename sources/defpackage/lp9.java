package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class lp9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        np9 np9Var = (np9) view;
        mk0 mk0Var = (mk0) accVar.H;
        ml9 ml9Var = (ml9) accVar.I;
        pp9 pp9Var = np9Var.w;
        boolean z3 = true;
        if (np9Var.a != mk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        np9Var.a = mk0Var;
        np9Var.F = ml9Var;
        np9Var.E = xd6.a0;
        np9Var.c(mk0Var);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        xmb xmbVar = new xmb((TL_iv.pageBlockTable) pageBlock);
        np9Var.G = xmbVar;
        pp9Var.setModel(xmbVar);
        LinkedHashSet linkedHashSet = np9Var.I;
        Objects.requireNonNull(linkedHashSet);
        pp9Var.setSelectionProvider(new pi9(linkedHashSet, (byte) 9));
        np9Var.B();
        tj9 tj9Var = np9Var.r;
        mk0 mk0Var2 = np9Var.a;
        if (mk0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = mk0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = cq9.l(richText);
                SpannableStringBuilder r = cq9.r(pageblocktable.title, null, true);
                mk0 mk0Var3 = np9Var.a;
                if (!mk0Var3.s) {
                    mk0Var3.s = true;
                    if (r.length() != 0 && (cq9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    mk0Var3.r = z3;
                }
                tj9Var.setAutoBold(np9Var.a.r);
                if (z2 || !String.valueOf(tj9Var.getText()).equals(l)) {
                    tj9Var.setTextSilently(bw3.m(r, tj9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    tj9Var.f();
                }
            }
        }
        np9Var.updateColors();
        np9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        np9 np9Var = new np9(context, trbVar);
        np9Var.setBackground(new kk9(xrb.v0(xrb.d6, trbVar)));
        return np9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
