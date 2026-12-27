package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class ko4 extends lh3 {
    public final so4 F;

    public ko4(so4 so4Var) {
        this.F = so4Var;
    }

    @Override
    public final void C(pp9 pp9Var, kh3 kh3Var) {
        super.C(pp9Var, kh3Var);
        View view = pp9Var.a;
        if (view instanceof qo4) {
            qo4 qo4Var = (qo4) view;
            if (qo4Var.x) {
                ValueAnimator valueAnimator = qo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    qo4Var.a.removeAllUpdateListeners();
                    qo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new io4(qo4Var, (byte) 0));
                ofFloat.addListener(new jo4(qo4Var, (byte) 0));
                qo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(pp9 pp9Var) {
        super.f(pp9Var);
        View view = pp9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof qo4) {
            ((qo4) view).a();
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
            ofFloat.addUpdateListener(new gh4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.pp9 r23, defpackage.ai9 r24, int r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ko4.r(pp9, ai9, int, int, int, int):boolean");
    }

    @Override
    public final void x(pp9 pp9Var) {
        pp9Var.a.setTranslationX(0.0f);
        View view = pp9Var.a;
        if (view instanceof qo4) {
            ((qo4) view).a();
        }
    }
}
