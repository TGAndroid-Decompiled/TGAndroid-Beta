package defpackage;

import android.animation.ValueAnimator;
public final class e61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g61 b;

    public e61(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                g61Var.invalidate();
                return;
            case 1:
                g61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                return;
            case 2:
                g61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                return;
            case 3:
                g61Var.getClass();
                g61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                return;
            default:
                g61Var.getClass();
                g61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                return;
        }
    }
}
