package defpackage;

import android.animation.ValueAnimator;
public final class ej4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lj4 b;

    public ej4(lj4 lj4Var, byte b) {
        this.a = b;
        this.b = lj4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj4 lj4Var = this.b;
        switch (b) {
            case 0:
                lj4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj4Var.invalidate();
                return;
            default:
                lj4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lj4Var.invalidate();
                return;
        }
    }
}
