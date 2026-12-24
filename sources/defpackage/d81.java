package defpackage;

import android.animation.ValueAnimator;
public final class d81 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f81 b;

    public d81(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                f81Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                f81Var.invalidate();
                return;
            case 1:
                f81Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                return;
            case 2:
                f81Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                return;
            case 3:
                f81Var.getClass();
                f81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                return;
            default:
                f81Var.getClass();
                f81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                return;
        }
    }
}
