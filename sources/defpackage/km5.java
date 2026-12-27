package defpackage;

import android.animation.ValueAnimator;
public final class km5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pm5 b;

    public km5(pm5 pm5Var, byte b) {
        this.a = b;
        this.b = pm5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm5Var.d0 = floatValue;
                pm5Var.e0.setAlpha(floatValue);
                pm5Var.a.invalidate();
                return;
            default:
                lm5 lm5Var = pm5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !pm5Var.L0) {
                    pm5Var.A0.setAlpha(1.0f);
                    pm5Var.L0 = true;
                    lm5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                pm5Var.A0.setRotationY(f);
                lm5Var.d.setRotationY(f);
                return;
        }
    }
}
