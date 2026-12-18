package defpackage;

import android.animation.ValueAnimator;
public final class rx0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ty0 b;

    public rx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                ty0Var.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty0Var.h();
                return;
            default:
                ty0Var.I.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
