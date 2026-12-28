package defpackage;

import android.animation.ValueAnimator;
public final class hg1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ig1 b;

    public hg1(ig1 ig1Var, byte b) {
        this.a = b;
        this.b = ig1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ig1 ig1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ig1Var.n = floatValue;
                ig1Var.f.setTranslationX(floatValue * nm.M(16.0f));
                ig1Var.d.setAlpha(ig1Var.n);
                return;
            default:
                ig1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = aje.t6;
                wie wieVar = ig1Var.b;
                int f = ro2.f(ig1Var.J, aje.u0(i, wieVar), aje.u0(aje.h6, wieVar));
                ig1Var.e.b(f);
                ig1Var.f.setTextColor(f);
                return;
        }
    }
}
