package defpackage;

import android.animation.ValueAnimator;
public final class fb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mb1 b;

    public fb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mb1Var.a0 = floatValue;
                mb1Var.b.setAlpha(1.0f - floatValue);
                if (mb1Var.Y == 3) {
                    mb1Var.c.setAlpha(1.0f - mb1Var.a0);
                }
                mb1Var.w.setAlpha(1.0f - mb1Var.a0);
                mb1Var.y = (mb1Var.a0 * 0.25f) + 0.5f;
                mb1Var.fragmentView.invalidate();
                return;
            default:
                mb1Var.w.invalidate();
                return;
        }
    }
}
