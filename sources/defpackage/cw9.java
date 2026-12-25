package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class cw9 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        boolean z2;
        float f;
        dw9 dw9Var = (dw9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        iy9 iy9Var = (iy9) yrcVar.I;
        pw9 pw9Var = dw9Var.d;
        boolean z3 = false;
        if (dw9Var.f != mn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        dw9Var.f = mn0Var;
        dw9Var.h = iy9Var;
        TL_iv.PageBlock pageBlock = mn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = dw9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = x2a.r(pageblockdetails.title, null, true);
            if (!mn0Var.s) {
                mn0Var.s = true;
                if (r.length() == 0 || (x2a.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                mn0Var.r = z3;
            }
            pw9Var.setAutoBold(mn0Var.r);
            if (!z2 && String.valueOf(pw9Var.getText()).equals(x2a.l(pageblockdetails.title))) {
                return;
            }
            pw9Var.setTextSilently(r);
            pw9Var.f();
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new dw9(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
