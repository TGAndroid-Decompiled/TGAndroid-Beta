package defpackage;

import android.animation.ValueAnimator;
public final class as8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ds8 b;

    public as8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds8Var.c(true);
                return;
            default:
                ds8Var.getClass();
                ds8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ds8Var.c(true);
                return;
        }
    }
}
