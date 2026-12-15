package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class lo9 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        boolean z2;
        float f;
        mo9 mo9Var = (mo9) view;
        wl0 wl0Var = (wl0) iicVar.H;
        tq9 tq9Var = (tq9) iicVar.I;
        zo9 zo9Var = mo9Var.d;
        boolean z3 = false;
        if (mo9Var.f != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        mo9Var.f = wl0Var;
        mo9Var.h = tq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = mo9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = iv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                if (r.length() == 0 || (iv9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                wl0Var.r = z3;
            }
            zo9Var.setAutoBold(wl0Var.r);
            if (!z2 && String.valueOf(zo9Var.getText()).equals(iv9.l(pageblockdetails.title))) {
                return;
            }
            zo9Var.setTextSilently(r);
            zo9Var.f();
        }
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new mo9(context, aybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
