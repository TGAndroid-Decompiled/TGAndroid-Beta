package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class gk9 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        boolean z2;
        float f;
        hk9 hk9Var = (hk9) view;
        xk0 xk0Var = (xk0) cdcVar.H;
        nm9 nm9Var = (nm9) cdcVar.I;
        tk9 tk9Var = hk9Var.d;
        boolean z3 = false;
        if (hk9Var.f != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        hk9Var.f = xk0Var;
        hk9Var.h = nm9Var;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = hk9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = cr9.r(pageblockdetails.title, null, true);
            if (!xk0Var.s) {
                xk0Var.s = true;
                if (r.length() == 0 || (cr9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                xk0Var.r = z3;
            }
            tk9Var.setAutoBold(xk0Var.r);
            if (!z2 && String.valueOf(tk9Var.getText()).equals(cr9.l(pageblockdetails.title))) {
                return;
            }
            tk9Var.setTextSilently(r);
            tk9Var.f();
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new hk9(context, vsbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
