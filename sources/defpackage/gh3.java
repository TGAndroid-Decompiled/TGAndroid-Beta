package defpackage;

import android.animation.ValueAnimator;
public final class gh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gk3 b;

    public gh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3Var.S4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                gk3Var.Y4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                gk3Var.W4(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
