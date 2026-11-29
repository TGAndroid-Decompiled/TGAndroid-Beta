package defpackage;

import android.animation.ValueAnimator;
public final class gp9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jp9 b;

    public gp9(jp9 jp9Var, byte b) {
        this.a = b;
        this.b = jp9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jp9 jp9Var = this.b;
        switch (b) {
            case 0:
                jp9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp9Var.g();
                return;
            default:
                jp9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp9Var.g();
                return;
        }
    }
}
