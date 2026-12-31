package defpackage;

import android.animation.ValueAnimator;
public final class oi3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jl3 b;

    public oi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                jl3Var.i5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                jl3Var.g5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
