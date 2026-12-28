package defpackage;

import android.animation.ValueAnimator;
public final class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wn7 b;

    public sv1(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
