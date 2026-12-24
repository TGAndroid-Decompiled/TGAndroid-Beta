package defpackage;

import android.animation.ValueAnimator;
public final class hw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jw4 b;

    public hw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                jw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4Var.invalidate();
                return;
            case 1:
                jw4Var.getClass();
                jw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jw4Var.invalidate();
                return;
            default:
                jw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4Var.invalidate();
                return;
        }
    }
}
