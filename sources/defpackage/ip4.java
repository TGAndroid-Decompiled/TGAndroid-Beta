package defpackage;

import android.animation.ValueAnimator;
public final class ip4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kp4 b;

    public ip4(kp4 kp4Var, byte b) {
        this.a = b;
        this.b = kp4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp4 kp4Var = this.b;
        switch (b) {
            case 0:
                kp4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                return;
            case 1:
                kp4Var.getClass();
                kp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kp4Var.invalidate();
                return;
            default:
                kp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                return;
        }
    }
}
