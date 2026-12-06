package defpackage;

import android.animation.ValueAnimator;
public final class ob8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dd8 b;

    public ob8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.h2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd8Var.T2 = floatValue;
                dd8Var.R2.setTransitionProgress(floatValue);
                return;
            default:
                dd8Var.x0(valueAnimator);
                return;
        }
    }
}
