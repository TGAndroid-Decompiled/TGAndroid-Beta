package defpackage;

import android.animation.ValueAnimator;
public final class j19 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n19 b;

    public j19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.H2.getLayoutParams().height = cn.Y1(floatValue, n19Var.I2[0].getHeight(), n19Var.I2[1].getHeight());
                n19Var.H2.requestLayout();
                return;
            default:
                n19Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.c.invalidate();
                return;
        }
    }
}
