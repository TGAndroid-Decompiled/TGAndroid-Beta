package defpackage;

import android.animation.ValueAnimator;
public final class pg5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vg5 b;

    public pg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg5Var.a0 = floatValue;
                vg5Var.b0.setAlpha(floatValue);
                vg5Var.a.invalidate();
                return;
            default:
                rg5 rg5Var = vg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !vg5Var.I0) {
                    vg5Var.x0.setAlpha(1.0f);
                    vg5Var.I0 = true;
                    rg5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                vg5Var.x0.setRotationY(f);
                rg5Var.d.setRotationY(f);
                return;
        }
    }
}
