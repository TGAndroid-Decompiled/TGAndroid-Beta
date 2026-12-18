package defpackage;

import android.animation.ValueAnimator;
public final class fz0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hz0 b;

    public fz0(hz0 hz0Var, byte b) {
        this.a = b;
        this.b = hz0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        hz0 hz0Var = this.b;
        switch (b) {
            case 0:
                jz0 jz0Var = hz0Var.K;
                jz0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                jz0Var.a0();
                jz0Var.i0(jz0Var.b.getTranslationY());
                hz0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.H = floatValue;
                jz0 jz0Var2 = hz0Var.K;
                jz0Var2.b.setTranslationX(floatValue);
                jz0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz0Var.H = floatValue2;
                jz0 jz0Var3 = hz0Var.K;
                jz0Var3.b.setTranslationX(floatValue2);
                jz0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz0 jz0Var4 = hz0Var.K;
                sc scVar = jz0Var4.b0;
                if (jz0Var4.q0) {
                    i = (int) (jz0Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                scVar.setAlpha(i);
                return;
            default:
                jz0 jz0Var5 = hz0Var.K;
                az0 az0Var = jz0Var5.c;
                if (az0Var != null) {
                    az0Var.invalidate();
                }
                jz0Var5.a0();
                return;
        }
    }
}
