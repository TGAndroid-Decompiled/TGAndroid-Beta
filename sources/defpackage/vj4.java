package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class vj4 extends ve3 {
    public final dk4 F;

    public vj4(dk4 dk4Var) {
        this.F = dk4Var;
    }

    @Override
    public final void C(bh9 bh9Var, ue3 ue3Var) {
        super.C(bh9Var, ue3Var);
        View view = bh9Var.a;
        if (view instanceof bk4) {
            bk4 bk4Var = (bk4) view;
            if (bk4Var.x) {
                ValueAnimator valueAnimator = bk4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    bk4Var.a.removeAllUpdateListeners();
                    bk4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new uj4(bk4Var, (byte) 0));
                ofFloat.addListener(new zi2(bk4Var, (byte) 27));
                bk4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(bh9 bh9Var) {
        super.f(bh9Var);
        View view = bh9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof bk4) {
            ((bk4) view).a();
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
    public final boolean r(defpackage.bh9 r23, defpackage.l99 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj4.r(bh9, l99, int, int, int, int):boolean");
    }

    @Override
    public final void x(bh9 bh9Var) {
        bh9Var.a.setTranslationX(0.0f);
        View view = bh9Var.a;
        if (view instanceof bk4) {
            ((bk4) view).a();
        }
    }
}
