package defpackage;

import android.animation.ValueAnimator;
public final class sk8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uk8 b;

    public sk8(uk8 uk8Var, byte b) {
        this.a = b;
        this.b = uk8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uk8 uk8Var = this.b;
        switch (b) {
            case 0:
                uk8Var.getClass();
                uk8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk8Var.invalidate();
                return;
            default:
                uk8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk8Var.invalidate();
                return;
        }
    }
}
