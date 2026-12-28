package defpackage;

import android.animation.ValueAnimator;
public final class ub1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bc1 b;

    public ub1(bc1 bc1Var, byte b) {
        this.a = b;
        this.b = bc1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bc1 bc1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bc1Var.d0 = floatValue;
                bc1Var.b.setAlpha(1.0f - floatValue);
                if (bc1Var.b0 == 3) {
                    bc1Var.c.setAlpha(1.0f - bc1Var.d0);
                }
                bc1Var.w.setAlpha(1.0f - bc1Var.d0);
                bc1Var.y = (bc1Var.d0 * 0.25f) + 0.5f;
                bc1Var.fragmentView.invalidate();
                return;
            default:
                bc1Var.w.invalidate();
                return;
        }
    }
}
