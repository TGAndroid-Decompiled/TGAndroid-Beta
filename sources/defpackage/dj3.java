package defpackage;

import android.animation.ValueAnimator;
public final class dj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final am3 b;

    public dj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.U4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                am3Var.a5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                am3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
