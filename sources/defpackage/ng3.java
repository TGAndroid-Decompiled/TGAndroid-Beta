package defpackage;

import android.animation.ValueAnimator;
public final class ng3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xg3 b;

    public ng3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                return;
            case 1:
                xg3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                return;
            default:
                xg3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                return;
        }
    }
}
