package defpackage;

import android.animation.ValueAnimator;
public final class mp7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hq7 b;

    public mp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq7Var.w1();
                return;
            default:
                hq7Var.P0();
                return;
        }
    }
}
