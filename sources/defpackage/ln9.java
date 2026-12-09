package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ln9 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        boolean z2;
        float f;
        mn9 mn9Var = (mn9) view;
        vl0 vl0Var = (vl0) sgcVar.H;
        sp9 sp9Var = (sp9) sgcVar.I;
        yn9 yn9Var = mn9Var.d;
        boolean z3 = false;
        if (mn9Var.f != vl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        mn9Var.f = vl0Var;
        mn9Var.h = sp9Var;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = mn9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = hu9.r(pageblockdetails.title, null, true);
            if (!vl0Var.s) {
                vl0Var.s = true;
                if (r.length() == 0 || (hu9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                vl0Var.r = z3;
            }
            yn9Var.setAutoBold(vl0Var.r);
            if (!z2 && String.valueOf(yn9Var.getText()).equals(hu9.l(pageblockdetails.title))) {
                return;
            }
            yn9Var.setTextSilently(r);
            yn9Var.f();
        }
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new mn9(context, iwbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
