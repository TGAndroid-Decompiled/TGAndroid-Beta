package defpackage;

import android.animation.ValueAnimator;
public final class kb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rb1 b;

    public kb1(rb1 rb1Var, byte b) {
        this.a = b;
        this.b = rb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rb1 rb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb1Var.a0 = floatValue;
                rb1Var.b.setAlpha(1.0f - floatValue);
                if (rb1Var.Y == 3) {
                    rb1Var.c.setAlpha(1.0f - rb1Var.a0);
                }
                rb1Var.w.setAlpha(1.0f - rb1Var.a0);
                rb1Var.y = (rb1Var.a0 * 0.25f) + 0.5f;
                rb1Var.fragmentView.invalidate();
                return;
            default:
                rb1Var.w.invalidate();
                return;
        }
    }
}
