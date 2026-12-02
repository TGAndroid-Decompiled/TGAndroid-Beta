package defpackage;

import android.animation.ValueAnimator;
public final class jo8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mo8 b;

    public jo8(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.c(true);
                return;
            default:
                mo8Var.getClass();
                mo8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.c(true);
                return;
        }
    }
}
