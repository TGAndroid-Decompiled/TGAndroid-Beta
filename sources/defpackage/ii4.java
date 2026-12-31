package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ii4 extends ad3 {
    public final qi4 F;

    public ii4(qi4 qi4Var) {
        this.F = qi4Var;
    }

    @Override
    public final void C(rc9 rc9Var, zc3 zc3Var) {
        super.C(rc9Var, zc3Var);
        View view = rc9Var.a;
        if (view instanceof oi4) {
            oi4 oi4Var = (oi4) view;
            if (oi4Var.x) {
                ValueAnimator valueAnimator = oi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    oi4Var.a.removeAllUpdateListeners();
                    oi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hi4(oi4Var, (byte) 0));
                ofFloat.addListener(new qg4(oi4Var, (byte) 1));
                oi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(rc9 rc9Var) {
        super.f(rc9Var);
        View view = rc9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof oi4) {
            ((oi4) view).a();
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
            ofFloat.addUpdateListener(new nb4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.rc9 r23, defpackage.n59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ii4.r(rc9, n59, int, int, int, int):boolean");
    }

    @Override
    public final void x(rc9 rc9Var) {
        rc9Var.a.setTranslationX(0.0f);
        View view = rc9Var.a;
        if (view instanceof oi4) {
            ((oi4) view).a();
        }
    }
}
