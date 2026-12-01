package defpackage;

import android.animation.ValueAnimator;
public final class jp7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gq7 b;

    public jp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gq7Var.g1();
                return;
            default:
                gq7Var.I0();
                return;
        }
    }
}
