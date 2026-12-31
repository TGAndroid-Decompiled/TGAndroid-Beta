package defpackage;

import android.animation.ValueAnimator;
public final class le5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qe5 b;

    public le5(qe5 qe5Var, byte b) {
        this.a = b;
        this.b = qe5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        qe5 qe5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qe5Var.d0 = floatValue;
                qe5Var.e0.setAlpha(floatValue);
                qe5Var.a.invalidate();
                return;
            default:
                me5 me5Var = qe5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !qe5Var.L0) {
                    qe5Var.A0.setAlpha(1.0f);
                    qe5Var.L0 = true;
                    me5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                qe5Var.A0.setRotationY(f);
                me5Var.d.setRotationY(f);
                return;
        }
    }
}
