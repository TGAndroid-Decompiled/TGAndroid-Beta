package defpackage;

import android.animation.ValueAnimator;
public final class eb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lb1 b;

    public eb1(lb1 lb1Var, byte b) {
        this.a = b;
        this.b = lb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lb1 lb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lb1Var.a0 = floatValue;
                lb1Var.b.setAlpha(1.0f - floatValue);
                if (lb1Var.Y == 3) {
                    lb1Var.c.setAlpha(1.0f - lb1Var.a0);
                }
                lb1Var.w.setAlpha(1.0f - lb1Var.a0);
                lb1Var.y = (lb1Var.a0 * 0.25f) + 0.5f;
                lb1Var.fragmentView.invalidate();
                return;
            default:
                lb1Var.w.invalidate();
                return;
        }
    }
}
