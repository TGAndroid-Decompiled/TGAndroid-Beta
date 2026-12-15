package defpackage;

import android.animation.ValueAnimator;
public final class sb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zb1 b;

    public sb1(zb1 zb1Var, byte b) {
        this.a = b;
        this.b = zb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zb1 zb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb1Var.a0 = floatValue;
                zb1Var.b.setAlpha(1.0f - floatValue);
                if (zb1Var.Y == 3) {
                    zb1Var.c.setAlpha(1.0f - zb1Var.a0);
                }
                zb1Var.w.setAlpha(1.0f - zb1Var.a0);
                zb1Var.y = (zb1Var.a0 * 0.25f) + 0.5f;
                zb1Var.fragmentView.invalidate();
                return;
            default:
                zb1Var.w.invalidate();
                return;
        }
    }
}
