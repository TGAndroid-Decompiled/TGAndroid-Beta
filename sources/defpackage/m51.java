package defpackage;

import android.animation.ValueAnimator;
public final class m51 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o51 b;

    public m51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                o51Var.invalidate();
                return;
            case 1:
                o51Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                return;
            case 2:
                o51Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                return;
            case 3:
                o51Var.getClass();
                o51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                return;
            default:
                o51Var.getClass();
                o51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o51Var.invalidate();
                return;
        }
    }
}
