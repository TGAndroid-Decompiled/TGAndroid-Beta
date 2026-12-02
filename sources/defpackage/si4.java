package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class si4 extends yd3 {
    public final aj4 F;

    public si4(aj4 aj4Var) {
        this.F = aj4Var;
    }

    @Override
    public final void C(pd9 pd9Var, xd3 xd3Var) {
        super.C(pd9Var, xd3Var);
        View view = pd9Var.a;
        if (view instanceof yi4) {
            yi4 yi4Var = (yi4) view;
            if (yi4Var.x) {
                ValueAnimator valueAnimator = yi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    yi4Var.a.removeAllUpdateListeners();
                    yi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ri4(yi4Var, (byte) 0));
                ofFloat.addListener(new ei2(yi4Var, (byte) 23));
                yi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(pd9 pd9Var) {
        super.f(pd9Var);
        View view = pd9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof yi4) {
            ((yi4) view).a();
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
            ofFloat.addUpdateListener(new yh4(this, (byte) 2));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.pd9 r23, defpackage.w59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.si4.r(pd9, w59, int, int, int, int):boolean");
    }

    @Override
    public final void x(pd9 pd9Var) {
        pd9Var.a.setTranslationX(0.0f);
        View view = pd9Var.a;
        if (view instanceof yi4) {
            ((yi4) view).a();
        }
    }
}
