package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class jp9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        boolean z2;
        float f;
        kp9 kp9Var = (kp9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        or9 or9Var = (or9) v6fVar.I;
        wp9 wp9Var = kp9Var.d;
        boolean z3 = false;
        if (kp9Var.f != nm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        kp9Var.f = nm0Var;
        kp9Var.h = or9Var;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = kp9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = dw9.r(pageblockdetails.title, null, true);
            if (!nm0Var.s) {
                nm0Var.s = true;
                if (r.length() == 0 || (dw9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                nm0Var.r = z3;
            }
            wp9Var.setAutoBold(nm0Var.r);
            if (!z2 && String.valueOf(wp9Var.getText()).equals(dw9.l(pageblockdetails.title))) {
                return;
            }
            wp9Var.setTextSilently(r);
            wp9Var.f();
        }
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new kp9(context, uleVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
