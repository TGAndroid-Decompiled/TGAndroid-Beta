package defpackage;

import android.animation.ValueAnimator;
public final class rk4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yk4 b;

    public rk4(yk4 yk4Var, byte b) {
        this.a = b;
        this.b = yk4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk4 yk4Var = this.b;
        switch (b) {
            case 0:
                yk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk4Var.invalidate();
                return;
            default:
                yk4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk4Var.invalidate();
                return;
        }
    }
}
