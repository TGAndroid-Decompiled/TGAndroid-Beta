package defpackage;

import android.animation.ValueAnimator;
public final class pm5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final um5 b;

    public pm5(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um5Var.d0 = floatValue;
                um5Var.e0.setAlpha(floatValue);
                um5Var.a.invalidate();
                return;
            default:
                qm5 qm5Var = um5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !um5Var.L0) {
                    um5Var.A0.setAlpha(1.0f);
                    um5Var.L0 = true;
                    qm5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                um5Var.A0.setRotationY(f);
                qm5Var.d.setRotationY(f);
                return;
        }
    }
}
