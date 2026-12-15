package defpackage;

import android.animation.ValueAnimator;
public final class rs7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pt7 b;

    public rs7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pt7Var.f2();
                return;
            default:
                pt7Var.q1();
                return;
        }
    }
}
