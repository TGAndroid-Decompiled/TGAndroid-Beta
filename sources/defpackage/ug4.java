package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ug4 extends ic3 {
    public final ch4 F;

    public ug4(ch4 ch4Var) {
        this.F = ch4Var;
    }

    @Override
    public final void C(na9 na9Var, hc3 hc3Var) {
        super.C(na9Var, hc3Var);
        View view = na9Var.a;
        if (view instanceof ah4) {
            ah4 ah4Var = (ah4) view;
            if (ah4Var.x) {
                ValueAnimator valueAnimator = ah4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ah4Var.a.removeAllUpdateListeners();
                    ah4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new tg4(ah4Var, (byte) 0));
                ofFloat.addListener(new ln2(ah4Var, (byte) 21));
                ah4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(na9 na9Var) {
        super.f(na9Var);
        View view = na9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof ah4) {
            ((ah4) view).a();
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
    public final boolean r(defpackage.na9 r23, defpackage.u29 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug4.r(na9, u29, int, int, int, int):boolean");
    }

    @Override
    public final void x(na9 na9Var) {
        na9Var.a.setTranslationX(0.0f);
        View view = na9Var.a;
        if (view instanceof ah4) {
            ((ah4) view).a();
        }
    }
}
