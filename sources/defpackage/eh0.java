package defpackage;

import android.animation.ValueAnimator;
public final class eh0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hh0 b;

    public eh0(hh0 hh0Var, byte b) {
        this.a = b;
        this.b = hh0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hh0 hh0Var = this.b;
        switch (b) {
            case 0:
                hh0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.L = true;
                hh0Var.invalidate();
                return;
            case 1:
                hh0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.L = true;
                hh0Var.invalidate();
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.z0 = floatValue;
                hh0Var.x0.setAlpha(floatValue);
                hh0Var.invalidate();
                return;
        }
    }
}
