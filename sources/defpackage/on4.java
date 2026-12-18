package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class on4 extends pg3 {
    public final wn4 F;

    public on4(wn4 wn4Var) {
        this.F = wn4Var;
    }

    @Override
    public final void C(co9 co9Var, og3 og3Var) {
        super.C(co9Var, og3Var);
        View view = co9Var.a;
        if (view instanceof un4) {
            un4 un4Var = (un4) view;
            if (un4Var.x) {
                ValueAnimator valueAnimator = un4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    un4Var.a.removeAllUpdateListeners();
                    un4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nn4(un4Var, (byte) 0));
                ofFloat.addListener(new bk2(un4Var, (byte) 28));
                un4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(co9 co9Var) {
        super.f(co9Var);
        View view = co9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof un4) {
            ((un4) view).a();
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
            ofFloat.addUpdateListener(new kg4(this, (byte) 6));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.co9 r23, defpackage.mg9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.on4.r(co9, mg9, int, int, int, int):boolean");
    }

    @Override
    public final void x(co9 co9Var) {
        co9Var.a.setTranslationX(0.0f);
        View view = co9Var.a;
        if (view instanceof un4) {
            ((un4) view).a();
        }
    }
}
