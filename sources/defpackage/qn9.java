package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class qn9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        boolean z2;
        float f;
        rn9 rn9Var = (rn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        vp9 vp9Var = (vp9) d3fVar.I;
        do9 do9Var = rn9Var.d;
        boolean z3 = false;
        if (rn9Var.f != nm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        rn9Var.f = nm0Var;
        rn9Var.h = vp9Var;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = rn9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = ju9.r(pageblockdetails.title, null, true);
            if (!nm0Var.s) {
                nm0Var.s = true;
                if (r.length() == 0 || (ju9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                nm0Var.r = z3;
            }
            do9Var.setAutoBold(nm0Var.r);
            if (!z2 && String.valueOf(do9Var.getText()).equals(ju9.l(pageblockdetails.title))) {
                return;
            }
            do9Var.setTextSilently(r);
            do9Var.f();
        }
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new rn9(context, wieVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
