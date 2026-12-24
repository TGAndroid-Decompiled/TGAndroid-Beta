package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class cx9 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        boolean z2;
        float f;
        dx9 dx9Var = (dx9) view;
        nn0 nn0Var = (nn0) htcVar.H;
        kz9 kz9Var = (kz9) htcVar.I;
        px9 px9Var = dx9Var.d;
        boolean z3 = false;
        if (dx9Var.f != nn0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        dx9Var.f = nn0Var;
        dx9Var.h = kz9Var;
        TL_iv.PageBlock pageBlock = nn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = dx9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = y3a.r(pageblockdetails.title, null, true);
            if (!nn0Var.s) {
                nn0Var.s = true;
                if (r.length() == 0 || (y3a.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                nn0Var.r = z3;
            }
            px9Var.setAutoBold(nn0Var.r);
            if (!z2 && String.valueOf(px9Var.getText()).equals(y3a.l(pageblockdetails.title))) {
                return;
            }
            px9Var.setTextSilently(r);
            px9Var.f();
        }
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new dx9(context, h8cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
