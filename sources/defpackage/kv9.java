package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class kv9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        boolean z2;
        float f;
        lv9 lv9Var = (lv9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        sx9 sx9Var = (sx9) zqcVar.I;
        yv9 yv9Var = lv9Var.d;
        boolean z3 = false;
        if (lv9Var.f != mm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        lv9Var.f = mm0Var;
        lv9Var.h = sx9Var;
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = lv9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = i2a.r(pageblockdetails.title, null, true);
            if (!mm0Var.s) {
                mm0Var.s = true;
                if (r.length() == 0 || (i2a.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                mm0Var.r = z3;
            }
            yv9Var.setAutoBold(mm0Var.r);
            if (!z2 && String.valueOf(yv9Var.getText()).equals(i2a.l(pageblockdetails.title))) {
                return;
            }
            yv9Var.setTextSilently(r);
            yv9Var.f();
        }
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new lv9(context, f6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
