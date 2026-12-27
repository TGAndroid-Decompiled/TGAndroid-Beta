package defpackage;

import android.animation.ValueAnimator;
public final class ph1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qh1 b;

    public ph1(qh1 qh1Var, byte b) {
        this.a = b;
        this.b = qh1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qh1 qh1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qh1Var.n = floatValue;
                qh1Var.f.setTranslationX(floatValue * an.M(16.0f));
                qh1Var.d.setAlpha(qh1Var.n);
                return;
            default:
                qh1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = ord.t6;
                krd krdVar = qh1Var.b;
                int f = gr2.f(qh1Var.J, ord.u0(i, krdVar), ord.u0(ord.h6, krdVar));
                qh1Var.e.b(f);
                qh1Var.f.setTextColor(f);
                return;
        }
    }
}
