package defpackage;

import android.animation.ValueAnimator;
public final class eh5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jh5 b;

    public eh5(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jh5Var.a0 = floatValue;
                jh5Var.b0.setAlpha(floatValue);
                jh5Var.a.invalidate();
                return;
            default:
                fh5 fh5Var = jh5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !jh5Var.I0) {
                    jh5Var.x0.setAlpha(1.0f);
                    jh5Var.I0 = true;
                    fh5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                jh5Var.x0.setRotationY(f);
                fh5Var.d.setRotationY(f);
                return;
        }
    }
}
