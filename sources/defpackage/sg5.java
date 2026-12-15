package defpackage;

import android.animation.ValueAnimator;
public final class sg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yg5 b;

    public sg5(yg5 yg5Var, byte b) {
        this.a = b;
        this.b = yg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg5Var.a0 = floatValue;
                yg5Var.b0.setAlpha(floatValue);
                yg5Var.a.invalidate();
                return;
            default:
                ug5 ug5Var = yg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !yg5Var.I0) {
                    yg5Var.x0.setAlpha(1.0f);
                    yg5Var.I0 = true;
                    ug5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                yg5Var.x0.setRotationY(f);
                ug5Var.d.setRotationY(f);
                return;
        }
    }
}
