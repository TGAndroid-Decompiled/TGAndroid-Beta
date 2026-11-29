package defpackage;

import android.animation.ValueAnimator;
public final class a61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final c61 b;

    public a61(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                c61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                c61Var.invalidate();
                return;
            case 1:
                c61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                return;
            case 2:
                c61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                return;
            case 3:
                c61Var.getClass();
                c61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                return;
            default:
                c61Var.getClass();
                c61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                return;
        }
    }
}
