package defpackage;

import android.animation.ValueAnimator;
public final class gn7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zn7 b;

    public gn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn7Var.T0();
                return;
            default:
                zn7Var.z0();
                return;
        }
    }
}
