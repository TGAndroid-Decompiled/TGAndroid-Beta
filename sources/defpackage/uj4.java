package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class uj4 extends qe3 {
    public final ck4 F;

    public uj4(ck4 ck4Var) {
        this.F = ck4Var;
    }

    @Override
    public final void C(cj9 cj9Var, pe3 pe3Var) {
        super.C(cj9Var, pe3Var);
        View view = cj9Var.a;
        if (view instanceof ak4) {
            ak4 ak4Var = (ak4) view;
            if (ak4Var.x) {
                ValueAnimator valueAnimator = ak4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ak4Var.a.removeAllUpdateListeners();
                    ak4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tj4(ak4Var, (byte) 0));
                ofFloat.addListener(new zi2(ak4Var, (byte) 27));
                ak4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(cj9 cj9Var) {
        super.f(cj9Var);
        View view = cj9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ak4) {
            ((ak4) view).a();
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
            ofFloat.addUpdateListener(new kd4(this, (byte) 5));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.cj9 r23, defpackage.mb9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj4.r(cj9, mb9, int, int, int, int):boolean");
    }

    @Override
    public final void x(cj9 cj9Var) {
        cj9Var.a.setTranslationX(0.0f);
        View view = cj9Var.a;
        if (view instanceof ak4) {
            ((ak4) view).a();
        }
    }
}
