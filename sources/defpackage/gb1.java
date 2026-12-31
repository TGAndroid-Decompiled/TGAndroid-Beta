package defpackage;

import android.animation.ValueAnimator;
public final class gb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nb1 b;

    public gb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb1Var.d0 = floatValue;
                nb1Var.b.setAlpha(1.0f - floatValue);
                if (nb1Var.b0 == 3) {
                    nb1Var.c.setAlpha(1.0f - nb1Var.d0);
                }
                nb1Var.w.setAlpha(1.0f - nb1Var.d0);
                nb1Var.y = (nb1Var.d0 * 0.25f) + 0.5f;
                nb1Var.fragmentView.invalidate();
                return;
            default:
                nb1Var.w.invalidate();
                return;
        }
    }
}
