package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class cj4 extends yd3 {
    public final kj4 F;

    public cj4(kj4 kj4Var) {
        this.F = kj4Var;
    }

    @Override
    public final void C(ue9 ue9Var, xd3 xd3Var) {
        super.C(ue9Var, xd3Var);
        View view = ue9Var.a;
        if (view instanceof ij4) {
            ij4 ij4Var = (ij4) view;
            if (ij4Var.x) {
                ValueAnimator valueAnimator = ij4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ij4Var.a.removeAllUpdateListeners();
                    ij4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bj4(ij4Var, (byte) 0));
                ofFloat.addListener(new ei2(ij4Var, (byte) 27));
                ij4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(ue9 ue9Var) {
        super.f(ue9Var);
        View view = ue9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ij4) {
            ((ij4) view).a();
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
            ofFloat.addUpdateListener(new zb4(this, (byte) 6));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.ue9 r34, defpackage.e79 r35, int r36, int r37, int r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cj4.r(ue9, e79, int, int, int, int):boolean");
    }

    @Override
    public final void x(ue9 ue9Var) {
        ue9Var.a.setTranslationX(0.0f);
        View view = ue9Var.a;
        if (view instanceof ij4) {
            ((ij4) view).a();
        }
    }
}
