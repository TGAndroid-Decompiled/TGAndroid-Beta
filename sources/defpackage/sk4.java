package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class sk4 extends qe3 {
    public final bl4 F;

    public sk4(bl4 bl4Var) {
        this.F = bl4Var;
    }

    @Override
    public final void C(kg9 kg9Var, pe3 pe3Var) {
        super.C(kg9Var, pe3Var);
        View view = kg9Var.a;
        if (view instanceof yk4) {
            yk4 yk4Var = (yk4) view;
            if (yk4Var.x) {
                ValueAnimator valueAnimator = yk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    yk4Var.a.removeAllUpdateListeners();
                    yk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new rk4(yk4Var, (byte) 0));
                ofFloat.addListener(new ti4(yk4Var, (byte) 1));
                yk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(kg9 kg9Var) {
        super.f(kg9Var);
        View view = kg9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof yk4) {
            ((yk4) view).a();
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
            ofFloat.addUpdateListener(new nd4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.kg9 r34, defpackage.b99 r35, int r36, int r37, int r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk4.r(kg9, b99, int, int, int, int):boolean");
    }

    @Override
    public final void x(kg9 kg9Var) {
        kg9Var.a.setTranslationX(0.0f);
        View view = kg9Var.a;
        if (view instanceof yk4) {
            ((yk4) view).a();
        }
    }
}
