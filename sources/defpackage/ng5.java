package defpackage;

import android.animation.ValueAnimator;
public final class ng5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final tg5 b;

    public ng5(tg5 tg5Var, byte b) {
        this.a = b;
        this.b = tg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg5Var.a0 = floatValue;
                tg5Var.b0.setAlpha(floatValue);
                tg5Var.a.invalidate();
                return;
            default:
                pg5 pg5Var = tg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !tg5Var.I0) {
                    tg5Var.x0.setAlpha(1.0f);
                    tg5Var.I0 = true;
                    pg5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                tg5Var.x0.setRotationY(f);
                pg5Var.d.setRotationY(f);
                return;
        }
    }
}
