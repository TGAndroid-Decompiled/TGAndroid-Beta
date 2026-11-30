package defpackage;

import android.animation.ValueAnimator;
public final class hc5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mc5 b;

    public hc5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc5Var.a0 = floatValue;
                mc5Var.b0.setAlpha(floatValue);
                mc5Var.a.invalidate();
                return;
            default:
                ic5 ic5Var = mc5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !mc5Var.I0) {
                    mc5Var.x0.setAlpha(1.0f);
                    mc5Var.I0 = true;
                    ic5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                mc5Var.x0.setRotationY(f);
                ic5Var.d.setRotationY(f);
                return;
        }
    }
}
