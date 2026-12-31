package defpackage;

import android.animation.ValueAnimator;
public final class hi4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oi4 b;

    public hi4(oi4 oi4Var, byte b) {
        this.a = b;
        this.b = oi4Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oi4 oi4Var = this.b;
        switch (b) {
            case 0:
                oi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi4Var.invalidate();
                return;
            default:
                oi4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi4Var.invalidate();
                return;
        }
    }
}
