package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class kk9 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        boolean z2;
        float f;
        lk9 lk9Var = (lk9) view;
        xk0 xk0Var = (xk0) hdcVar.H;
        rm9 rm9Var = (rm9) hdcVar.I;
        xk9 xk9Var = lk9Var.d;
        boolean z3 = false;
        if (lk9Var.f != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        lk9Var.f = xk0Var;
        lk9Var.h = rm9Var;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = lk9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = gr9.r(pageblockdetails.title, null, true);
            if (!xk0Var.s) {
                xk0Var.s = true;
                if (r.length() == 0 || (gr9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                xk0Var.r = z3;
            }
            xk9Var.setAutoBold(xk0Var.r);
            if (!z2 && String.valueOf(xk9Var.getText()).equals(gr9.l(pageblockdetails.title))) {
                return;
            }
            xk9Var.setTextSilently(r);
            xk9Var.f();
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new lk9(context, atbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
