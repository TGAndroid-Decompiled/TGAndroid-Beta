package defpackage;

import android.animation.ValueAnimator;
public final class cs7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zs7 b;

    public cs7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zs7Var.e2();
                return;
            default:
                zs7Var.p1();
                return;
        }
    }
}
