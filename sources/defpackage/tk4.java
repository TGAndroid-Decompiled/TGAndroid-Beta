package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class tk4 extends re3 {
    public final cl4 F;

    public tk4(cl4 cl4Var) {
        this.F = cl4Var;
    }

    @Override
    public final void C(ci9 ci9Var, qe3 qe3Var) {
        super.C(ci9Var, qe3Var);
        View view = ci9Var.a;
        if (view instanceof zk4) {
            zk4 zk4Var = (zk4) view;
            if (zk4Var.x) {
                ValueAnimator valueAnimator = zk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zk4Var.a.removeAllUpdateListeners();
                    zk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new sk4(zk4Var, (byte) 0));
                ofFloat.addListener(new ui4(zk4Var, (byte) 1));
                zk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(ci9 ci9Var) {
        super.f(ci9Var);
        View view = ci9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof zk4) {
            ((zk4) view).a();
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
            ofFloat.addUpdateListener(new od4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.ci9 r34, defpackage.ua9 r35, int r36, int r37, int r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk4.r(ci9, ua9, int, int, int, int):boolean");
    }

    @Override
    public final void x(ci9 ci9Var) {
        ci9Var.a.setTranslationX(0.0f);
        View view = ci9Var.a;
        if (view instanceof zk4) {
            ((zk4) view).a();
        }
    }
}
