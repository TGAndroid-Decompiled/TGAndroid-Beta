package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import j$.util.Objects;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class us9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        ws9 ws9Var = (ws9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        wo9 wo9Var = (wo9) yfcVar.I;
        ys9 ys9Var = ws9Var.w;
        boolean z3 = true;
        if (ws9Var.a != ql0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ws9Var.a = ql0Var;
        ws9Var.F = wo9Var;
        ws9Var.E = fg6.a0;
        ws9Var.c(ql0Var);
        TL_iv.PageBlock pageBlock = ql0Var.b;
        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
            return;
        }
        sqb sqbVar = new sqb((TL_iv.pageBlockTable) pageBlock);
        ws9Var.G = sqbVar;
        ys9Var.setModel(sqbVar);
        LinkedHashSet linkedHashSet = ws9Var.I;
        Objects.requireNonNull(linkedHashSet);
        ys9Var.setSelectionProvider(new am9(linkedHashSet, (byte) 9));
        ws9Var.A();
        en9 en9Var = ws9Var.r;
        ql0 ql0Var2 = ws9Var.a;
        if (ql0Var2 != null) {
            TL_iv.PageBlock pageBlock2 = ql0Var2.b;
            if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                TL_iv.RichText richText = pageblocktable.title;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                    pageblocktable.title = richText;
                }
                String l = mt9.l(richText);
                SpannableStringBuilder r = mt9.r(pageblocktable.title, null, true);
                ql0 ql0Var3 = ws9Var.a;
                if (!ql0Var3.s) {
                    ql0Var3.s = true;
                    if (r.length() != 0 && (mt9.q(0, r.length(), r) & 1) == 0) {
                        z3 = false;
                    }
                    ql0Var3.r = z3;
                }
                en9Var.setAutoBold(ws9Var.a.r);
                if (z2 || !String.valueOf(en9Var.getText()).equals(l)) {
                    en9Var.setTextSilently(yx3.m(r, en9Var.getPaint().getFontMetricsInt(), false, null, 0));
                    en9Var.f();
                }
            }
        }
        ws9Var.updateColors();
        ws9Var.x.requestLayout();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        ws9 ws9Var = new ws9(context, nvbVar);
        ws9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        return ws9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
