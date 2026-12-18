package defpackage;

import android.animation.ValueAnimator;
public final class ry8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uy8 b;

    public ry8(uy8 uy8Var, byte b) {
        this.a = b;
        this.b = uy8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uy8 uy8Var = this.b;
        switch (b) {
            case 0:
                uy8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy8Var.c(true);
                return;
            default:
                uy8Var.getClass();
                uy8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy8Var.c(true);
                return;
        }
    }
}
