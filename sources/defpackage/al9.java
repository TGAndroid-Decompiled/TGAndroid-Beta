package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class al9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        boolean z2;
        float f;
        bl9 bl9Var = (bl9) view;
        kl0 kl0Var = (kl0) cecVar.H;
        gn9 gn9Var = (gn9) cecVar.I;
        nl9 nl9Var = bl9Var.d;
        boolean z3 = false;
        if (bl9Var.f != kl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        bl9Var.f = kl0Var;
        bl9Var.h = gn9Var;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = bl9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = wr9.r(pageblockdetails.title, null, true);
            if (!kl0Var.s) {
                kl0Var.s = true;
                if (r.length() == 0 || (wr9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                kl0Var.r = z3;
            }
            nl9Var.setAutoBold(kl0Var.r);
            if (!z2 && String.valueOf(nl9Var.getText()).equals(wr9.l(pageblockdetails.title))) {
                return;
            }
            nl9Var.setTextSilently(r);
            nl9Var.f();
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new bl9(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
