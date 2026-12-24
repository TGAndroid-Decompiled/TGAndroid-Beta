package defpackage;

import android.animation.ValueAnimator;
public final class tm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ym5 b;

    public tm5(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym5Var.d0 = floatValue;
                ym5Var.e0.setAlpha(floatValue);
                ym5Var.a.invalidate();
                return;
            default:
                um5 um5Var = ym5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ym5Var.L0) {
                    ym5Var.A0.setAlpha(1.0f);
                    ym5Var.L0 = true;
                    um5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ym5Var.A0.setRotationY(f);
                um5Var.d.setRotationY(f);
                return;
        }
    }
}
