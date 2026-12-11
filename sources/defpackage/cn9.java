package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class cn9 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        boolean z2;
        float f;
        dn9 dn9Var = (dn9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        kp9 kp9Var = (kp9) ggcVar.I;
        pn9 pn9Var = dn9Var.d;
        boolean z3 = false;
        if (dn9Var.f != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        dn9Var.f = wl0Var;
        dn9Var.h = kp9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = dn9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = zt9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                if (r.length() == 0 || (zt9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                wl0Var.r = z3;
            }
            pn9Var.setAutoBold(wl0Var.r);
            if (!z2 && String.valueOf(pn9Var.getText()).equals(zt9.l(pageblockdetails.title))) {
                return;
            }
            pn9Var.setTextSilently(r);
            pn9Var.f();
        }
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new dn9(context, ewbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
