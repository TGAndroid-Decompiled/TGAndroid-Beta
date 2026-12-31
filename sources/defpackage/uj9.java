package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class uj9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        float f;
        vj9 vj9Var = (vj9) view;
        hm0 hm0Var = (hm0) affVar.H;
        xl9 xl9Var = (xl9) affVar.I;
        gk9 gk9Var = vj9Var.d;
        boolean z3 = false;
        if (vj9Var.f != hm0Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        vj9Var.f = hm0Var;
        vj9Var.h = xl9Var;
        wjc wjcVar = hm0Var.b;
        if (wjcVar instanceof mkc) {
            mkc mkcVar = (mkc) wjcVar;
            AnimatedArrowDrawable animatedArrowDrawable = vj9Var.c;
            if (mkcVar.open) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            animatedArrowDrawable.a(f);
            SpannableStringBuilder r = eq9.r(mkcVar.title, null, true);
            if (!hm0Var.s) {
                hm0Var.s = true;
                if (r.length() == 0 || (eq9.q(0, r.length(), r) & 1) != 0) {
                    z3 = true;
                }
                hm0Var.r = z3;
            }
            gk9Var.setAutoBold(hm0Var.r);
            if (!z2 && String.valueOf(gk9Var.getText()).equals(eq9.l(mkcVar.title))) {
                return;
            }
            gk9Var.setTextSilently(r);
            gk9Var.f();
        }
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new vj9(context, wueVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
