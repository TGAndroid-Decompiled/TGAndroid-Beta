package defpackage;

import android.animation.ValueAnimator;
public final class dh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dk3 b;

    public dh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3Var.S4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                dk3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                dk3Var.W4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
