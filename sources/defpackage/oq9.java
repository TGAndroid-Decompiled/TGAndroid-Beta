package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class oq9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        qq9 qq9Var = (qq9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        pm9 pm9Var = (pm9) fdcVar.I;
        sq9 sq9Var = qq9Var.w;
        boolean z3 = true;
        if (qq9Var.a != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        qq9Var.a = xk0Var;
        qq9Var.F = pm9Var;
        qq9Var.E = ve6.a0;
        qq9Var.c(xk0Var);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        dob dobVar = new dob((TL_iv.pageBlockTable) pageBlock);
        qq9Var.G = dobVar;
        sq9Var.setModel(dobVar);
        LinkedHashSet linkedHashSet = qq9Var.I;
        Objects.requireNonNull(linkedHashSet);
        sq9Var.setSelectionProvider(new fg9(linkedHashSet, (byte) 10));
        qq9Var.A();
        wk9 wk9Var = qq9Var.r;
        xk0 xk0Var2 = qq9Var.a;
        if (xk0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = xk0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = fr9.l(richText);
                SpannableStringBuilder r = fr9.r(pageblocktable.title, null, true);
                xk0 xk0Var3 = qq9Var.a;
                if (!xk0Var3.s) {
                    xk0Var3.s = true;
                    if (r.length() != 0 && (fr9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    xk0Var3.r = z3;
                }
                wk9Var.setAutoBold(qq9Var.a.r);
                if (z2 || !String.valueOf(wk9Var.getText()).equals(l)) {
                    wk9Var.setTextSilently(zw3.m(r, wk9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    wk9Var.f();
                }
            }
        }
        qq9Var.updateColors();
        qq9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        qq9 qq9Var = new qq9(context, ysbVar);
        qq9Var.setBackground(new nl9(ctb.v0(ctb.d6, ysbVar)));
        return qq9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
