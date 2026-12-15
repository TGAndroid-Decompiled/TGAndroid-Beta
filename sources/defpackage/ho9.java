package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ho9 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        boolean z2;
        float f;
        io9 io9Var = (io9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        pq9 pq9Var = (pq9) zhcVar.I;
        vo9 vo9Var = io9Var.d;
        boolean z3 = false;
        if (io9Var.f != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        io9Var.f = wl0Var;
        io9Var.h = pq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = io9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = ev9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                if (r.length() == 0 || (ev9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                wl0Var.r = z3;
            }
            vo9Var.setAutoBold(wl0Var.r);
            if (!z2 && String.valueOf(vo9Var.getText()).equals(ev9.l(pageblockdetails.title))) {
                return;
            }
            vo9Var.setTextSilently(r);
            vo9Var.f();
        }
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new io9(context, rxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
