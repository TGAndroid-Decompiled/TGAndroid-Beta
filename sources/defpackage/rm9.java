package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class rm9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        boolean z2;
        float f;
        sm9 sm9Var = (sm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        xo9 xo9Var = (xo9) yfcVar.I;
        en9 en9Var = sm9Var.d;
        boolean z3 = false;
        if (sm9Var.f != ql0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        sm9Var.f = ql0Var;
        sm9Var.h = xo9Var;
        TL_iv.PageBlock pageBlock = ql0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = sm9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = mt9.r(pageblockdetails.title, null, true);
            if (!ql0Var.s) {
                ql0Var.s = true;
                if (r.length() == 0 || (mt9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                ql0Var.r = z3;
            }
            en9Var.setAutoBold(ql0Var.r);
            if (!z2 && String.valueOf(en9Var.getText()).equals(mt9.l(pageblockdetails.title))) {
                return;
            }
            en9Var.setTextSilently(r);
            en9Var.f();
        }
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new sm9(context, nvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
