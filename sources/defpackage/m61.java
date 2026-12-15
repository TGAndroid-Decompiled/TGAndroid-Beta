package defpackage;

import android.animation.ValueAnimator;
public final class m61 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o61 b;

    public m61(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                o61Var.invalidate();
                return;
            case 1:
                o61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                return;
            case 2:
                o61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                return;
            case 3:
                o61Var.getClass();
                o61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                return;
            default:
                o61Var.getClass();
                o61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o61Var.invalidate();
                return;
        }
    }
}
