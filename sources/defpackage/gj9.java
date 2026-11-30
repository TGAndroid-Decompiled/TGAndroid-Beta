package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class gj9 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        boolean z2;
        float f;
        hj9 hj9Var = (hj9) view;
        mk0 mk0Var = (mk0) accVar.H;
        nl9 nl9Var = (nl9) accVar.I;
        tj9 tj9Var = hj9Var.d;
        boolean z3 = false;
        if (hj9Var.f != mk0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        hj9Var.f = mk0Var;
        hj9Var.h = nl9Var;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = hj9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = cq9.r(pageblockdetails.title, null, true);
            if (!mk0Var.s) {
                mk0Var.s = true;
                if (r.length() == 0 || (cq9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                mk0Var.r = z3;
            }
            tj9Var.setAutoBold(mk0Var.r);
            if (!z2 && String.valueOf(tj9Var.getText()).equals(cq9.l(pageblockdetails.title))) {
                return;
            }
            tj9Var.setTextSilently(r);
            tj9Var.f();
        }
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new hj9(context, trbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
