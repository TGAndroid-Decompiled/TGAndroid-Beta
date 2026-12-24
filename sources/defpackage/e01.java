package defpackage;

import android.animation.ValueAnimator;
public final class e01 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final g01 b;

    public e01(g01 g01Var, byte b) {
        this.a = b;
        this.b = g01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        g01 g01Var = this.b;
        switch (b) {
            case 0:
                i01 i01Var = g01Var.K;
                i01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                i01Var.b0();
                i01Var.j0(i01Var.b.getTranslationY());
                g01Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g01Var.H = floatValue;
                i01 i01Var2 = g01Var.K;
                i01Var2.b.setTranslationX(floatValue);
                i01Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g01Var.H = floatValue2;
                i01 i01Var3 = g01Var.K;
                i01Var3.b.setTranslationX(floatValue2);
                i01Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i01 i01Var4 = g01Var.K;
                ud udVar = i01Var4.b0;
                if (i01Var4.q0) {
                    i = (int) (i01Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                udVar.setAlpha(i);
                return;
            default:
                i01 i01Var5 = g01Var.K;
                zz0 zz0Var = i01Var5.c;
                if (zz0Var != null) {
                    zz0Var.invalidate();
                }
                i01Var5.b0();
                return;
        }
    }
}
