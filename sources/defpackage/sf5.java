package defpackage;

import android.animation.ValueAnimator;
public final class sf5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yf5 b;

    public sf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf5Var.a0 = floatValue;
                yf5Var.b0.setAlpha(floatValue);
                yf5Var.a.invalidate();
                return;
            default:
                uf5 uf5Var = yf5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !yf5Var.I0) {
                    yf5Var.x0.setAlpha(1.0f);
                    yf5Var.I0 = true;
                    uf5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                yf5Var.x0.setRotationY(f);
                uf5Var.d.setRotationY(f);
                return;
        }
    }
}
