package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ri4 extends yd3 {
    public final zi4 F;

    public ri4(zi4 zi4Var) {
        this.F = zi4Var;
    }

    @Override
    public final void C(od9 od9Var, xd3 xd3Var) {
        super.C(od9Var, xd3Var);
        View view = od9Var.a;
        if (view instanceof xi4) {
            xi4 xi4Var = (xi4) view;
            if (xi4Var.x) {
                ValueAnimator valueAnimator = xi4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    xi4Var.a.removeAllUpdateListeners();
                    xi4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new qi4(xi4Var, (byte) 0));
                ofFloat.addListener(new ei2(xi4Var, (byte) 23));
                xi4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(od9 od9Var) {
        super.f(od9Var);
        View view = od9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof xi4) {
            ((xi4) view).a();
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
            ofFloat.addUpdateListener(new xh4(this, (byte) 2));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.od9 r23, defpackage.v59 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri4.r(od9, v59, int, int, int, int):boolean");
    }

    @Override
    public final void x(od9 od9Var) {
        od9Var.a.setTranslationX(0.0f);
        View view = od9Var.a;
        if (view instanceof xi4) {
            ((xi4) view).a();
        }
    }
}
