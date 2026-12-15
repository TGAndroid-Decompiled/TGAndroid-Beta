package defpackage;

import android.animation.ValueAnimator;
public final class ur8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xr8 b;

    public ur8(xr8 xr8Var, byte b) {
        this.a = b;
        this.b = xr8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xr8 xr8Var = this.b;
        switch (b) {
            case 0:
                xr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xr8Var.c(true);
                return;
            default:
                xr8Var.getClass();
                xr8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xr8Var.c(true);
                return;
        }
    }
}
