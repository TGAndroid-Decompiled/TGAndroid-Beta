package defpackage;

import android.animation.ValueAnimator;
public final class vq3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xq3 b;

    public vq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                xq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq3Var.requestLayout();
                gy2 gy2Var = xq3Var.c;
                if (gy2Var != null) {
                    gy2Var.accept(Float.valueOf(xq3Var.a));
                    return;
                }
                return;
            default:
                xq3Var.getClass();
                xq3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq3Var.requestLayout();
                gy2 gy2Var2 = xq3Var.c;
                if (gy2Var2 != null) {
                    gy2Var2.accept(Float.valueOf(xq3Var.a));
                    return;
                }
                return;
        }
    }
}
