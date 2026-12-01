package defpackage;

import android.animation.ValueAnimator;
public final class ip7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dq7 b;

    public ip7(dq7 dq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dq7Var.e1();
                return;
            default:
                dq7Var.G0();
                return;
        }
    }
}
