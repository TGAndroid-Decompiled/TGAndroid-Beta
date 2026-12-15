package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ko9 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        float f;
        lo9 lo9Var = (lo9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        sq9 sq9Var = (sq9) gicVar.I;
        yo9 yo9Var = lo9Var.d;
        boolean z3 = false;
        if (lo9Var.f != wl0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        lo9Var.f = wl0Var;
        lo9Var.h = sq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = lo9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = hv9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                if (r.length() == 0 || (hv9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                wl0Var.r = z3;
            }
            yo9Var.setAutoBold(wl0Var.r);
            if (!z2 && String.valueOf(yo9Var.getText()).equals(hv9.l(pageblockdetails.title))) {
                return;
            }
            yo9Var.setTextSilently(r);
            yo9Var.f();
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new lo9(context, yxbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
