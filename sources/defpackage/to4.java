package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class to4 extends th3 {
    public final bp4 F;

    public to4(bp4 bp4Var) {
        this.F = bp4Var;
    }

    @Override
    public final void C(vp9 vp9Var, sh3 sh3Var) {
        super.C(vp9Var, sh3Var);
        View view = vp9Var.a;
        if (view instanceof zo4) {
            zo4 zo4Var = (zo4) view;
            if (zo4Var.x) {
                ValueAnimator valueAnimator = zo4Var.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    zo4Var.a.removeAllUpdateListeners();
                    zo4Var.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new ro4(zo4Var, (byte) 0));
                ofFloat.addListener(new so4(zo4Var, (byte) 0));
                zo4Var.a = ofFloat;
                ofFloat.setDuration(this.e);
                ofFloat.start();
            }
        }
    }

    @Override
    public final void f(vp9 vp9Var) {
        super.f(vp9Var);
        View view = vp9Var.a;
        view.setTranslationX(0.0f);
        if (view instanceof zo4) {
            ((zo4) view).a();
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
            ofFloat.addUpdateListener(new nh4(this, (byte) 7));
            ofFloat.setDuration(this.e);
            ofFloat.start();
        }
        super.m();
    }

    @Override
    public final boolean r(defpackage.vp9 r34, defpackage.gi9 r35, int r36, int r37, int r38, int r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to4.r(vp9, gi9, int, int, int, int):boolean");
    }

    @Override
    public final void x(vp9 vp9Var) {
        vp9Var.a.setTranslationX(0.0f);
        View view = vp9Var.a;
        if (view instanceof zo4) {
            ((zo4) view).a();
        }
    }
}
