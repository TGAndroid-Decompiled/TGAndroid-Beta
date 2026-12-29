package defpackage;

import android.animation.ValueAnimator;
public final class it8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lt8 b;

    public it8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                lt8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c(true);
                return;
            default:
                lt8Var.getClass();
                lt8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.c(true);
                return;
        }
    }
}
