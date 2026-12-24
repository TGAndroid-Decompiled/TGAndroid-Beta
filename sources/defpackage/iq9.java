package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class iq9 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        boolean z2;
        float f;
        jq9 jq9Var = (jq9) view;
        vl0 vl0Var = (vl0) ykcVar.H;
        qs9 qs9Var = (qs9) ykcVar.I;
        wq9 wq9Var = jq9Var.d;
        boolean z3 = false;
        if (jq9Var.f != vl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        jq9Var.f = vl0Var;
        jq9Var.h = qs9Var;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = jq9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = fx9.r(pageblockdetails.title, null, true);
            if (!vl0Var.s) {
                vl0Var.s = true;
                if (r.length() == 0 || (fx9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                vl0Var.r = z3;
            }
            wq9Var.setAutoBold(vl0Var.r);
            if (!z2 && String.valueOf(wq9Var.getText()).equals(fx9.l(pageblockdetails.title))) {
                return;
            }
            wq9Var.setTextSilently(r);
            wq9Var.f();
        }
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new jq9(context, k0cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
