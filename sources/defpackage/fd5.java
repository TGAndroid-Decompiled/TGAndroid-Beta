package defpackage;

import android.animation.ValueAnimator;
public final class fd5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ld5 b;

    public fd5(ld5 ld5Var, byte b) {
        this.a = b;
        this.b = ld5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld5Var.a0 = floatValue;
                ld5Var.b0.setAlpha(floatValue);
                ld5Var.a.invalidate();
                return;
            default:
                hd5 hd5Var = ld5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ld5Var.I0) {
                    ld5Var.x0.setAlpha(1.0f);
                    ld5Var.I0 = true;
                    hd5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ld5Var.x0.setRotationY(f);
                hd5Var.d.setRotationY(f);
                return;
        }
    }
}
