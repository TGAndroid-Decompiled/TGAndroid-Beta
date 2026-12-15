package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class no9 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        boolean z2;
        float f;
        oo9 oo9Var = (oo9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        vq9 vq9Var = (vq9) kicVar.I;
        bp9 bp9Var = oo9Var.d;
        boolean z3 = false;
        if (oo9Var.f != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        oo9Var.f = wl0Var;
        oo9Var.h = vq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = oo9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = lv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                if (r.length() == 0 || (lv9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                wl0Var.r = z3;
            }
            bp9Var.setAutoBold(wl0Var.r);
            if (!z2 && String.valueOf(bp9Var.getText()).equals(lv9.l(pageblockdetails.title))) {
                return;
            }
            bp9Var.setTextSilently(r);
            bp9Var.f();
        }
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new oo9(context, cybVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
