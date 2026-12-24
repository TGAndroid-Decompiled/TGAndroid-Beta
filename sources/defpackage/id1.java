package defpackage;

import android.animation.ValueAnimator;
public final class id1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pd1 b;

    public id1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd1Var.d0 = floatValue;
                pd1Var.b.setAlpha(1.0f - floatValue);
                if (pd1Var.b0 == 3) {
                    pd1Var.c.setAlpha(1.0f - pd1Var.d0);
                }
                pd1Var.w.setAlpha(1.0f - pd1Var.d0);
                pd1Var.y = (pd1Var.d0 * 0.25f) + 0.5f;
                pd1Var.fragmentView.invalidate();
                return;
            default:
                pd1Var.w.invalidate();
                return;
        }
    }
}
