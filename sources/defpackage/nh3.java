package defpackage;

import android.animation.ValueAnimator;
public final class nh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xh3 b;

    public nh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 0:
                xh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                return;
            case 1:
                xh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                return;
            default:
                xh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh3Var.invalidate();
                return;
        }
    }
}
