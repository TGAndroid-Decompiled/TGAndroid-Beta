package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class ns9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        TL_iv.RichText richText;
        os9 os9Var = (os9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        ms9 ms9Var = (ms9) yfcVar.I;
        en9 en9Var = os9Var.r;
        os9Var.a = ql0Var;
        os9Var.s = ms9Var;
        os9Var.f(ul.M(16.0f), ul.M(1.0f), ul.M(16.0f), ul.M(8.0f));
        os9Var.c(ql0Var);
        if (ms9Var != null) {
            richText = (TL_iv.RichText) ((vo9) ms9Var).a.v3.get(Long.valueOf(ql0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(en9Var.getText()).equals(mt9.l(richText))) {
            en9Var.setTextSilently(yx3.m(mt9.r(richText, null, true), en9Var.getPaint().getFontMetricsInt(), false, null, 0));
            en9Var.f();
        }
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new os9(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
