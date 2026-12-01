package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class dq9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        TL_iv.RichText richText;
        eq9 eq9Var = (eq9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        cq9 cq9Var = (cq9) cdcVar.I;
        tk9 tk9Var = eq9Var.r;
        eq9Var.a = xk0Var;
        eq9Var.s = cq9Var;
        eq9Var.f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        eq9Var.c(xk0Var);
        if (cq9Var != null) {
            richText = (TL_iv.RichText) ((lm9) cq9Var).a.u3.get(Long.valueOf(xk0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(tk9Var.getText()).equals(cr9.l(richText))) {
            tk9Var.setTextSilently(yw3.m(cr9.r(richText, null, true), tk9Var.getPaint().getFontMetricsInt(), false, null, 0));
            tk9Var.f();
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new eq9(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
