package defpackage;

import android.animation.ValueAnimator;
public final class oe5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final te5 b;

    public oe5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te5Var.a0 = floatValue;
                te5Var.b0.setAlpha(floatValue);
                te5Var.a.invalidate();
                return;
            default:
                pe5 pe5Var = te5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !te5Var.I0) {
                    te5Var.x0.setAlpha(1.0f);
                    te5Var.I0 = true;
                    pe5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                te5Var.x0.setRotationY(f);
                pe5Var.d.setRotationY(f);
                return;
        }
    }
}
