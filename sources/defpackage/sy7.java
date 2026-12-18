package defpackage;

import android.animation.ValueAnimator;
public final class sy7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pz7 b;

    public sy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz7Var.m2();
                return;
            default:
                pz7Var.x1();
                return;
        }
    }
}
