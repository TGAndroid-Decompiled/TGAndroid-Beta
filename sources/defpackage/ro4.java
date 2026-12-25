package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ro4 extends rh3 {
    public final ap4 F;

    public ro4(ap4 ap4Var) {
        this.F = ap4Var;
    }

    @Override
    public final void C(vo9 vo9Var, qh3 qh3Var) {
        super.C(vo9Var, qh3Var);
        View view = vo9Var.a;
        if (view instanceof xo4) {
            xo4 xo4Var = (xo4) view;
            if (xo4Var.x) {
                ValueAnimator valueAnimator = xo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xo4Var.a.removeAllUpdateListeners();
                    xo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new po4(xo4Var, (byte) 0));
                ofFloat.addListener(new qo4(xo4Var, (byte) 0));
                xo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(vo9 vo9Var) {
        super.f(vo9Var);
        View view = vo9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof xo4) {
            ((xo4) view).a();
        }
    }

    @Override
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.1f);
            ofFloat.addUpdateListener(new lh4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.vo9 r23, defpackage.gh9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro4.r(vo9, gh9, int, int, int, int):boolean");
    }

    @Override
    public final void x(vo9 vo9Var) {
        vo9Var.a.setTranslationX(0.0f);
        View view = vo9Var.a;
        if (view instanceof xo4) {
            ((xo4) view).a();
        }
    }
}
