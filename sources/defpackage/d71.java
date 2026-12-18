package defpackage;

import android.animation.ValueAnimator;
public final class d71 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f71 b;

    public d71(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                f71Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                f71Var.invalidate();
                return;
            case 1:
                f71Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                return;
            case 2:
                f71Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                return;
            case 3:
                f71Var.getClass();
                f71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                return;
            default:
                f71Var.getClass();
                f71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                return;
        }
    }
}
