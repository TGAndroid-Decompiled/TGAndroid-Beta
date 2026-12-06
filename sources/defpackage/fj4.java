package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class fj4 extends ee3 {
    public final nj4 F;

    public fj4(nj4 nj4Var) {
        this.F = nj4Var;
    }

    @Override
    public final void C(ef9 ef9Var, de3 de3Var) {
        super.C(ef9Var, de3Var);
        View view = ef9Var.a;
        if (view instanceof lj4) {
            lj4 lj4Var = (lj4) view;
            if (lj4Var.x) {
                ValueAnimator valueAnimator = lj4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    lj4Var.a.removeAllUpdateListeners();
                    lj4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ej4(lj4Var, (byte) 0));
                ofFloat.addListener(new ji2(lj4Var, (byte) 27));
                lj4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(ef9 ef9Var) {
        super.f(ef9Var);
        View view = ef9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof lj4) {
            ((lj4) view).a();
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
            ofFloat.addUpdateListener(new dc4(this, (byte) 6));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.ef9 r23, defpackage.n79 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj4.r(ef9, n79, int, int, int, int):boolean");
    }

    @Override
    public final void x(ef9 ef9Var) {
        ef9Var.a.setTranslationX(0.0f);
        View view = ef9Var.a;
        if (view instanceof lj4) {
            ((lj4) view).a();
        }
    }
}
