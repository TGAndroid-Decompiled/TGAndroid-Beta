package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ah4 extends lc3 {
    public final ih4 F;

    public ah4(ih4 ih4Var) {
        this.F = ih4Var;
    }

    @Override
    public final void C(ub9 ub9Var, kc3 kc3Var) {
        super.C(ub9Var, kc3Var);
        View view = ub9Var.a;
        if (view instanceof gh4) {
            gh4 gh4Var = (gh4) view;
            if (gh4Var.x) {
                ValueAnimator valueAnimator = gh4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    gh4Var.a.removeAllUpdateListeners();
                    gh4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new zg4(gh4Var, (byte) 0));
                ofFloat.addListener(new mn2(gh4Var, (byte) 21));
                gh4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(ub9 ub9Var) {
        super.f(ub9Var);
        View view = ub9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof gh4) {
            ((gh4) view).a();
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
            ofFloat.addUpdateListener(new dz1(this, (byte) 29));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.ub9 r23, defpackage.a49 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah4.r(ub9, a49, int, int, int, int):boolean");
    }

    @Override
    public final void x(ub9 ub9Var) {
        ub9Var.a.setTranslationX(0.0f);
        View view = ub9Var.a;
        if (view instanceof gh4) {
            ((gh4) view).a();
        }
    }
}
