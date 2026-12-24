package defpackage;

import android.animation.ValueAnimator;
public final class j61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final l61 b;

    public j61(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                l61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l61Var.invalidate();
                return;
            case 1:
                l61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                return;
            case 2:
                l61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                return;
            case 3:
                l61Var.getClass();
                l61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                return;
            default:
                l61Var.getClass();
                l61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                return;
        }
    }
}
