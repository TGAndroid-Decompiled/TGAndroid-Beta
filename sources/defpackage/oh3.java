package defpackage;

import android.animation.ValueAnimator;
public final class oh3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yh3 b;

    public oh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                return;
            case 1:
                yh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                return;
            default:
                yh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                return;
        }
    }
}
