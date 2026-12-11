package defpackage;

import android.animation.ValueAnimator;
public final class ry0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ty0 b;

    public ry0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                vy0 vy0Var = ty0Var.H;
                vy0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vy0Var.b0();
                vy0Var.j0(vy0Var.b.getTranslationY());
                ty0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty0Var.E = floatValue;
                vy0 vy0Var2 = ty0Var.H;
                vy0Var2.b.setTranslationX(floatValue);
                vy0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ty0Var.E = floatValue2;
                vy0 vy0Var3 = ty0Var.H;
                vy0Var3.b.setTranslationX(floatValue2);
                vy0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vy0 vy0Var4 = ty0Var.H;
                rc rcVar = vy0Var4.Y;
                if (vy0Var4.n0) {
                    i = (int) (vy0Var4.o0 * floatValue3);
                } else {
                    i = 0;
                }
                rcVar.setAlpha(i);
                return;
            default:
                vy0 vy0Var5 = ty0Var.H;
                my0 my0Var = vy0Var5.c;
                if (my0Var != null) {
                    my0Var.invalidate();
                }
                vy0Var5.b0();
                return;
        }
    }
}
