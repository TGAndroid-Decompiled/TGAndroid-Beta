package defpackage;

import android.animation.ValueAnimator;
public final class sa1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final za1 b;

    public sa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                za1Var.a0 = floatValue;
                za1Var.b.setAlpha(1.0f - floatValue);
                if (za1Var.Y == 3) {
                    za1Var.c.setAlpha(1.0f - za1Var.a0);
                }
                za1Var.w.setAlpha(1.0f - za1Var.a0);
                za1Var.y = (za1Var.a0 * 0.25f) + 0.5f;
                za1Var.fragmentView.invalidate();
                return;
            default:
                za1Var.w.invalidate();
                return;
        }
    }
}
