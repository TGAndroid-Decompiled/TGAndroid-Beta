package defpackage;

import android.animation.ValueAnimator;
public final class ie5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ne5 b;

    public ie5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.a0 = floatValue;
                ne5Var.b0.setAlpha(floatValue);
                ne5Var.a.invalidate();
                return;
            default:
                je5 je5Var = ne5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ne5Var.I0) {
                    ne5Var.x0.setAlpha(1.0f);
                    ne5Var.I0 = true;
                    je5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ne5Var.x0.setRotationY(f);
                je5Var.d.setRotationY(f);
                return;
        }
    }
}
