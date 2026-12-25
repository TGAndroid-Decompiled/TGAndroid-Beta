package defpackage;

import android.animation.ValueAnimator;
public final class gd1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nd1 b;

    public gd1(nd1 nd1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd1Var.d0 = floatValue;
                nd1Var.b.setAlpha(1.0f - floatValue);
                if (nd1Var.b0 == 3) {
                    nd1Var.c.setAlpha(1.0f - nd1Var.d0);
                }
                nd1Var.w.setAlpha(1.0f - nd1Var.d0);
                nd1Var.y = (nd1Var.d0 * 0.25f) + 0.5f;
                nd1Var.fragmentView.invalidate();
                return;
            default:
                nd1Var.w.invalidate();
                return;
        }
    }
}
