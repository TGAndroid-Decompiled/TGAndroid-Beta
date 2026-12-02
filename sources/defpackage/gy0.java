package defpackage;

import android.animation.ValueAnimator;
public final class gy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iy0 b;

    public gy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ky0 ky0Var = iy0Var.H;
                ky0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ky0Var.b0();
                ky0Var.j0(ky0Var.b.getTranslationY());
                iy0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0Var.E = floatValue;
                ky0 ky0Var2 = iy0Var.H;
                ky0Var2.b.setTranslationX(floatValue);
                ky0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iy0Var.E = floatValue2;
                ky0 ky0Var3 = iy0Var.H;
                ky0Var3.b.setTranslationX(floatValue2);
                ky0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ky0 ky0Var4 = iy0Var.H;
                oc ocVar = ky0Var4.Y;
                if (ky0Var4.n0) {
                    i = (int) (ky0Var4.o0 * floatValue3);
                } else {
                    i = 0;
                }
                ocVar.setAlpha(i);
                return;
            default:
                ky0 ky0Var5 = iy0Var.H;
                by0 by0Var = ky0Var5.c;
                if (by0Var != null) {
                    by0Var.invalidate();
                }
                ky0Var5.b0();
                return;
        }
    }
}
