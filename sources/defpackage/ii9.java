package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ii9 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        boolean z2;
        float f;
        ji9 ji9Var = (ji9) view;
        ml0 ml0Var = (ml0) ebcVar.H;
        qk9 qk9Var = (qk9) ebcVar.I;
        vi9 vi9Var = ji9Var.d;
        boolean z3 = false;
        if (ji9Var.f != ml0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        ji9Var.f = ml0Var;
        ji9Var.h = qk9Var;
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            AnimatedArrowDrawable animatedArrowDrawable = ji9Var.c;
            if (pageblockdetails.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = ep9.r(pageblockdetails.title, null, true);
            if (!ml0Var.s) {
                ml0Var.s = true;
                if (r.length() == 0 || (ep9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                ml0Var.r = z3;
            }
            vi9Var.setAutoBold(ml0Var.r);
            if (!z2 && String.valueOf(vi9Var.getText()).equals(ep9.l(pageblockdetails.title))) {
                return;
            }
            vi9Var.setTextSilently(r);
            vi9Var.f();
        }
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ji9(context, wqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
