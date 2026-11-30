package defpackage;

import android.animation.ValueAnimator;
public final class e88 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final t98 b;

    public e88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t98Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t98Var.j3 = floatValue;
                t98Var.h3.setTransitionProgress(floatValue);
                return;
            default:
                t98Var.D0(valueAnimator);
                return;
        }
    }
}
