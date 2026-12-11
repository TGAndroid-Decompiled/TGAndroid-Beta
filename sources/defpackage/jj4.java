package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class jj4 extends he3 {
    public final rj4 F;

    public jj4(rj4 rj4Var) {
        this.F = rj4Var;
    }

    @Override
    public final void C(zf9 zf9Var, ge3 ge3Var) {
        super.C(zf9Var, ge3Var);
        View view = zf9Var.a;
        if (view instanceof pj4) {
            pj4 pj4Var = (pj4) view;
            if (pj4Var.x) {
                ValueAnimator valueAnimator = pj4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    pj4Var.a.removeAllUpdateListeners();
                    pj4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ij4(pj4Var, (byte) 0));
                ofFloat.addListener(new ni2(pj4Var, (byte) 27));
                pj4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(zf9 zf9Var) {
        super.f(zf9Var);
        View view = zf9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof pj4) {
            ((pj4) view).a();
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
            ofFloat.addUpdateListener(new wc4(this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.zf9 r34, defpackage.k89 r35, int r36, int r37, int r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj4.r(zf9, k89, int, int, int, int):boolean");
    }

    @Override
    public final void x(zf9 zf9Var) {
        zf9Var.a.setTranslationX(0.0f);
        View view = zf9Var.a;
        if (view instanceof pj4) {
            ((pj4) view).a();
        }
    }
}
