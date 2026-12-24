package defpackage;

import android.animation.ValueAnimator;
public final class vl8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jn8 b;

    public vl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                jn8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn8Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn8Var.X2 = floatValue;
                jn8Var.V2.setTransitionProgress(floatValue);
                return;
            default:
                jn8Var.x0(valueAnimator);
                return;
        }
    }
}
