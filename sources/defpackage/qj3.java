package defpackage;

import android.animation.ValueAnimator;
public final class qj3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final om3 b;

    public qj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.U4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                om3Var.a5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                om3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
