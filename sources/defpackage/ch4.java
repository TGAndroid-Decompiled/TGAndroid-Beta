package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ch4 extends hd3 {
    public final kh4 F;

    public ch4(kh4 kh4Var) {
        this.F = kh4Var;
    }

    @Override
    public final void C(xa9 xa9Var, gd3 gd3Var) {
        super.C(xa9Var, gd3Var);
        View view = xa9Var.a;
        if (view instanceof ih4) {
            ih4 ih4Var = (ih4) view;
            if (ih4Var.x) {
                ValueAnimator valueAnimator = ih4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ih4Var.a.removeAllUpdateListeners();
                    ih4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bh4(ih4Var, (byte) 0));
                ofFloat.addListener(new wh2(ih4Var, (byte) 23));
                ih4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(xa9 xa9Var) {
        super.f(xa9Var);
        View view = xa9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ih4) {
            ((ih4) view).a();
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
            ofFloat.addUpdateListener(new ah4(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.xa9 r23, defpackage.b39 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch4.r(xa9, b39, int, int, int, int):boolean");
    }

    @Override
    public final void x(xa9 xa9Var) {
        xa9Var.a.setTranslationX(0.0f);
        View view = xa9Var.a;
        if (view instanceof ih4) {
            ((ih4) view).a();
        }
    }
}
