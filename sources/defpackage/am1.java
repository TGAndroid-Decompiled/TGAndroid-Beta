package defpackage;

import android.animation.ValueAnimator;
public final class am1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ov1 b;
    public final rl1 c;

    public am1(ov1 ov1Var, rl1 rl1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = rl1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl1 rl1Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Z9 = gl.M(30.0f) * floatValue;
                ov1Var.M7();
                rl1Var.setAlpha(floatValue);
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Z9 = gl.M(30.0f) * floatValue2;
                ov1Var.M7();
                ov1Var.O7();
                rl1Var.setAlpha(floatValue2);
                return;
        }
    }
}
