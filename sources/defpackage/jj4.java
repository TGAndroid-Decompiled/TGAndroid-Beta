package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class jj4 extends je3 {
    public final rj4 F;

    public jj4(rj4 rj4Var) {
        this.F = rj4Var;
    }

    @Override
    public final void C(ig9 ig9Var, ie3 ie3Var) {
        super.C(ig9Var, ie3Var);
        View view = ig9Var.a;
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
    public final void f(ig9 ig9Var) {
        super.f(ig9Var);
        View view = ig9Var.a;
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
            ofFloat.addUpdateListener(new gc4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.ig9 r23, defpackage.t89 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj4.r(ig9, t89, int, int, int, int):boolean");
    }

    @Override
    public final void x(ig9 ig9Var) {
        ig9Var.a.setTranslationX(0.0f);
        View view = ig9Var.a;
        if (view instanceof pj4) {
            ((pj4) view).a();
        }
    }
}
