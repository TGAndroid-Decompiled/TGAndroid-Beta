package defpackage;

import android.animation.ValueAnimator;
public final class ga1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final na1 b;

    public ga1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                na1Var.a0 = floatValue;
                na1Var.b.setAlpha(1.0f - floatValue);
                if (na1Var.Y == 3) {
                    na1Var.c.setAlpha(1.0f - na1Var.a0);
                }
                na1Var.w.setAlpha(1.0f - na1Var.a0);
                na1Var.y = (na1Var.a0 * 0.25f) + 0.5f;
                na1Var.fragmentView.invalidate();
                return;
            default:
                na1Var.w.invalidate();
                return;
        }
    }
}
