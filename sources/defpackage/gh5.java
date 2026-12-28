package defpackage;

import android.animation.ValueAnimator;
public final class gh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lh5 b;

    public gh5(lh5 lh5Var, byte b) {
        this.a = b;
        this.b = lh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lh5Var.d0 = floatValue;
                lh5Var.e0.setAlpha(floatValue);
                lh5Var.a.invalidate();
                return;
            default:
                hh5 hh5Var = lh5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !lh5Var.L0) {
                    lh5Var.A0.setAlpha(1.0f);
                    lh5Var.L0 = true;
                    hh5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                lh5Var.A0.setRotationY(f);
                hh5Var.d.setRotationY(f);
                return;
        }
    }
}
