package defpackage;

import android.animation.ValueAnimator;
public final class dh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nh3 b;

    public dh3(nh3 nh3Var, byte b) {
        this.a = b;
        this.b = nh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nh3 nh3Var = this.b;
        switch (b) {
            case 0:
                nh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                return;
            case 1:
                nh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                return;
            default:
                nh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh3Var.invalidate();
                return;
        }
    }
}
