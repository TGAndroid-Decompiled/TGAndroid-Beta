package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class jk9 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        boolean z2;
        float f;
        kk9 kk9Var = (kk9) view;
        xk0 xk0Var = (xk0) fdcVar.H;
        qm9 qm9Var = (qm9) fdcVar.I;
        wk9 wk9Var = kk9Var.d;
        boolean z3 = false;
        if (kk9Var.f != xk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        kk9Var.f = xk0Var;
        kk9Var.h = qm9Var;
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = kk9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = fr9.r(pageblockdetails.title, null, true);
            if (!xk0Var.s) {
                xk0Var.s = true;
                if (r.length() == 0 || (fr9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                xk0Var.r = z3;
            }
            wk9Var.setAutoBold(xk0Var.r);
            if (!z2 && String.valueOf(wk9Var.getText()).equals(fr9.l(pageblockdetails.title))) {
                return;
            }
            wk9Var.setTextSilently(r);
            wk9Var.f();
        }
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new kk9(context, ysbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
