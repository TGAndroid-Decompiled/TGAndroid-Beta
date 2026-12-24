package defpackage;

import android.animation.ValueAnimator;
public final class e09 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h09 b;

    public e09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                h09Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.c(true);
                return;
            default:
                h09Var.getClass();
                h09Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h09Var.c(true);
                return;
        }
    }
}
