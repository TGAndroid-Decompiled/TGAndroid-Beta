package defpackage;

import android.animation.ValueAnimator;
public final class gi0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ji0 b;

    public gi0(ji0 ji0Var, byte b) {
        this.a = b;
        this.b = ji0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ji0 ji0Var = this.b;
        switch (b) {
            case 0:
                ji0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.L = true;
                ji0Var.invalidate();
                return;
            case 1:
                ji0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.L = true;
                ji0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.z0 = floatValue;
                ji0Var.x0.setAlpha(floatValue);
                ji0Var.invalidate();
                return;
        }
    }
}
