package defpackage;

import android.animation.ValueAnimator;
public final class cb5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hb5 b;

    public cb5(hb5 hb5Var, byte b) {
        this.a = b;
        this.b = hb5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        hb5 hb5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb5Var.a0 = floatValue;
                hb5Var.b0.setAlpha(floatValue);
                hb5Var.a.invalidate();
                return;
            default:
                db5 db5Var = hb5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !hb5Var.I0) {
                    hb5Var.x0.setAlpha(1.0f);
                    hb5Var.I0 = true;
                    db5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                hb5Var.x0.setRotationY(f);
                db5Var.d.setRotationY(f);
                return;
        }
    }
}
