package defpackage;

import android.animation.ValueAnimator;
public final class pb1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wb1 b;

    public pb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb1Var.a0 = floatValue;
                wb1Var.b.setAlpha(1.0f - floatValue);
                if (wb1Var.Y == 3) {
                    wb1Var.c.setAlpha(1.0f - wb1Var.a0);
                }
                wb1Var.w.setAlpha(1.0f - wb1Var.a0);
                wb1Var.y = (wb1Var.a0 * 0.25f) + 0.5f;
                wb1Var.fragmentView.invalidate();
                return;
            default:
                wb1Var.w.invalidate();
                return;
        }
    }
}
