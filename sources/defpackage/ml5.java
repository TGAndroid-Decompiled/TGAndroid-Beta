package defpackage;

import android.animation.ValueAnimator;
public final class ml5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rl5 b;

    public ml5(rl5 rl5Var, byte b) {
        this.a = b;
        this.b = rl5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        rl5 rl5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl5Var.d0 = floatValue;
                rl5Var.e0.setAlpha(floatValue);
                rl5Var.a.invalidate();
                return;
            default:
                nl5 nl5Var = rl5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !rl5Var.L0) {
                    rl5Var.A0.setAlpha(1.0f);
                    rl5Var.L0 = true;
                    nl5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                rl5Var.A0.setRotationY(f);
                nl5Var.d.setRotationY(f);
                return;
        }
    }
}
