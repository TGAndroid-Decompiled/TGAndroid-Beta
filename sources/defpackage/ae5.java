package defpackage;

import android.animation.ValueAnimator;
public final class ae5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ge5 b;

    public ae5(ge5 ge5Var, byte b) {
        this.a = b;
        this.b = ge5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ge5Var.a0 = floatValue;
                ge5Var.b0.setAlpha(floatValue);
                ge5Var.a.invalidate();
                return;
            default:
                ce5 ce5Var = ge5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ge5Var.I0) {
                    ge5Var.x0.setAlpha(1.0f);
                    ge5Var.I0 = true;
                    ce5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ge5Var.x0.setRotationY(f);
                ce5Var.d.setRotationY(f);
                return;
        }
    }
}
