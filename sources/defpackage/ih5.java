package defpackage;

import android.animation.ValueAnimator;
public final class ih5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nh5 b;

    public ih5(nh5 nh5Var, byte b) {
        this.a = b;
        this.b = nh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh5Var.d0 = floatValue;
                nh5Var.e0.setAlpha(floatValue);
                nh5Var.a.invalidate();
                return;
            default:
                jh5 jh5Var = nh5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !nh5Var.L0) {
                    nh5Var.A0.setAlpha(1.0f);
                    nh5Var.L0 = true;
                    jh5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                nh5Var.A0.setRotationY(f);
                jh5Var.d.setRotationY(f);
                return;
        }
    }
}
