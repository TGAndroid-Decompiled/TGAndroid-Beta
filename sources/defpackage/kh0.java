package defpackage;

import android.animation.ValueAnimator;
public final class kh0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nh0 b;

    public kh0(nh0 nh0Var, byte b) {
        this.a = b;
        this.b = nh0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nh0 nh0Var = this.b;
        switch (b) {
            case 0:
                nh0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.L = true;
                nh0Var.invalidate();
                return;
            case 1:
                nh0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.L = true;
                nh0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.z0 = floatValue;
                nh0Var.x0.setAlpha(floatValue);
                nh0Var.invalidate();
                return;
        }
    }
}
