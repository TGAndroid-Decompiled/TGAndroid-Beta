package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class gm9 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        float f;
        hm9 hm9Var = (hm9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        mo9 mo9Var = (mo9) rfcVar.I;
        tm9 tm9Var = hm9Var.d;
        boolean z3 = false;
        if (hm9Var.f != kl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        hm9Var.f = kl0Var;
        hm9Var.h = mo9Var;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = hm9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = bt9.r(pageblockdetails.title, null, true);
            if (!kl0Var.s) {
                kl0Var.s = true;
                if (r.length() == 0 || (bt9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                kl0Var.r = z3;
            }
            tm9Var.setAutoBold(kl0Var.r);
            if (!z2 && String.valueOf(tm9Var.getText()).equals(bt9.l(pageblockdetails.title))) {
                return;
            }
            tm9Var.setTextSilently(r);
            tm9Var.f();
        }
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new hm9(context, hvbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
