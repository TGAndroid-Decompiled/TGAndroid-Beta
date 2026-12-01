package defpackage;

import android.animation.ValueAnimator;
public final class tn8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wn8 b;

    public tn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                wn8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c(true);
                return;
            default:
                wn8Var.getClass();
                wn8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn8Var.c(true);
                return;
        }
    }
}
