package defpackage;

import android.animation.ValueAnimator;
public final class qm8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sm8 b;

    public qm8(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        switch (b) {
            case 0:
                sm8Var.getClass();
                sm8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm8Var.invalidate();
                return;
            default:
                sm8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm8Var.invalidate();
                return;
        }
    }
}
