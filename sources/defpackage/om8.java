package defpackage;

import android.animation.ValueAnimator;
public final class om8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rm8 b;

    public om8(rm8 rm8Var, byte b) {
        this.a = b;
        this.b = rm8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rm8 rm8Var = this.b;
        switch (b) {
            case 0:
                rm8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.c(true);
                return;
            default:
                rm8Var.getClass();
                rm8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.c(true);
                return;
        }
    }
}
