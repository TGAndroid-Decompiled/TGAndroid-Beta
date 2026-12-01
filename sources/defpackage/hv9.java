package defpackage;

import android.animation.ValueAnimator;
public final class hv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final yv9 b;

    public hv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                yv9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                yv9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv9Var.f.requestLayout();
                return;
            default:
                yv9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lqa lqaVar = yv9Var.F;
                if (lqaVar.getTitleTextView() != null) {
                    lqaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
