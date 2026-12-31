package defpackage;

import android.animation.ValueAnimator;
public final class oy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qy0 b;

    public oy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                sy0 sy0Var = qy0Var.K;
                sy0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                sy0Var.b0();
                sy0Var.j0(sy0Var.b.getTranslationY());
                qy0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy0Var.H = floatValue;
                sy0 sy0Var2 = qy0Var.K;
                sy0Var2.b.setTranslationX(floatValue);
                sy0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy0Var.H = floatValue2;
                sy0 sy0Var3 = qy0Var.K;
                sy0Var3.b.setTranslationX(floatValue2);
                sy0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0 sy0Var4 = qy0Var.K;
                sd sdVar = sy0Var4.b0;
                if (sy0Var4.q0) {
                    i = (int) (sy0Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                sdVar.setAlpha(i);
                return;
            default:
                sy0 sy0Var5 = qy0Var.K;
                jy0 jy0Var = sy0Var5.c;
                if (jy0Var != null) {
                    jy0Var.invalidate();
                }
                sy0Var5.b0();
                return;
        }
    }
}
