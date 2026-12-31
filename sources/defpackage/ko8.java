package defpackage;

import android.animation.ValueAnimator;
public final class ko8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final no8 b;

    public ko8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 0:
                no8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.c(true);
                return;
            default:
                no8Var.getClass();
                no8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.c(true);
                return;
        }
    }
}
