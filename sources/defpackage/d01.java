package defpackage;

import android.animation.ValueAnimator;
public final class d01 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final f01 b;

    public d01(f01 f01Var, byte b) {
        this.a = b;
        this.b = f01Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        f01 f01Var = this.b;
        switch (b) {
            case 0:
                h01 h01Var = f01Var.K;
                h01Var.b.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                h01Var.b0();
                h01Var.j0(h01Var.b.getTranslationY());
                f01Var.invalidate();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f01Var.H = floatValue;
                h01 h01Var2 = f01Var.K;
                h01Var2.b.setTranslationX(floatValue);
                h01Var2.c.invalidate();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f01Var.H = floatValue2;
                h01 h01Var3 = f01Var.K;
                h01Var3.b.setTranslationX(floatValue2);
                h01Var3.c.invalidate();
                return;
            case 3:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h01 h01Var4 = f01Var.K;
                ud udVar = h01Var4.b0;
                if (h01Var4.q0) {
                    i = (int) (h01Var4.r0 * floatValue3);
                } else {
                    i = 0;
                }
                udVar.setAlpha(i);
                return;
            default:
                h01 h01Var5 = f01Var.K;
                yz0 yz0Var = h01Var5.c;
                if (yz0Var != null) {
                    yz0Var.invalidate();
                }
                h01Var5.b0();
                return;
        }
    }
}
