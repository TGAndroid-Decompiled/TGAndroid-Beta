package defpackage;

import android.animation.ValueAnimator;
public final class vn3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xn3 b;

    public vn3(xn3 xn3Var, byte b) {
        this.a = b;
        this.b = xn3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn3 xn3Var = this.b;
        switch (b) {
            case 0:
                xn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn3Var.requestLayout();
                ov2 ov2Var = xn3Var.c;
                if (ov2Var != null) {
                    ov2Var.accept(Float.valueOf(xn3Var.a));
                    return;
                }
                return;
            default:
                xn3Var.getClass();
                xn3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn3Var.requestLayout();
                ov2 ov2Var2 = xn3Var.c;
                if (ov2Var2 != null) {
                    ov2Var2.accept(Float.valueOf(xn3Var.a));
                    return;
                }
                return;
        }
    }
}
