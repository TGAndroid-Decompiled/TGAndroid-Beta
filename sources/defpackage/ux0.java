package defpackage;

import android.animation.ValueAnimator;
public final class ux0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wx0 b;

    public ux0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                yx0 yx0Var = wx0Var.H;
                yx0Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yx0Var.b0();
                yx0Var.j0(yx0Var.b.getTranslationY());
                wx0Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx0Var.E = floatValue;
                yx0 yx0Var2 = wx0Var.H;
                yx0Var2.b.setTranslationX(floatValue);
                yx0Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx0Var.E = floatValue2;
                yx0 yx0Var3 = wx0Var.H;
                yx0Var3.b.setTranslationX(floatValue2);
                yx0Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx0 yx0Var4 = wx0Var.H;
                gc gcVar = yx0Var4.Y;
                if (yx0Var4.n0) {
                    i = (int) (yx0Var4.o0 * floatValue3);
                } else {
                    i = 0;
                }
                gcVar.setAlpha(i);
                return;
            default:
                yx0 yx0Var5 = wx0Var.H;
                px0 px0Var = yx0Var5.c;
                if (px0Var != null) {
                    px0Var.invalidate();
                }
                yx0Var5.b0();
                return;
        }
    }
}
