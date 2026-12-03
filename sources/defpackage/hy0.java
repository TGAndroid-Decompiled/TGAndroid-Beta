package defpackage;

import android.animation.ValueAnimator;
public final class hy0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jy0 b;

    public hy0(jy0 jy0Var, byte b) {
        this.a = b;
        this.b = jy0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        jy0 jy0Var = this.b;
        switch (b) {
            case 0:
                ly0 ly0Var = jy0Var.H;
                ly0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ly0Var.b0();
                ly0Var.j0(ly0Var.b.getTranslationY());
                jy0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0Var.E = floatValue;
                ly0 ly0Var2 = jy0Var.H;
                ly0Var2.b.setTranslationX(floatValue);
                ly0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy0Var.E = floatValue2;
                ly0 ly0Var3 = jy0Var.H;
                ly0Var3.b.setTranslationX(floatValue2);
                ly0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ly0 ly0Var4 = jy0Var.H;
                pc pcVar = ly0Var4.Y;
                if (ly0Var4.n0) {
                    i = (int) (ly0Var4.o0 * floatValue3);
                } else {
                    i = 0;
                }
                pcVar.setAlpha(i);
                return;
            default:
                ly0 ly0Var5 = jy0Var.H;
                cy0 cy0Var = ly0Var5.c;
                if (cy0Var != null) {
                    cy0Var.invalidate();
                }
                ly0Var5.b0();
                return;
        }
    }
}
