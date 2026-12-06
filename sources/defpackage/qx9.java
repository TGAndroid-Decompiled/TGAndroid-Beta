package defpackage;

import android.animation.ValueAnimator;
public final class qx9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final hy9 b;

    public qx9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                hy9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                hy9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy9Var.f.requestLayout();
                return;
            default:
                hy9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ata ataVar = hy9Var.F;
                if (ataVar.getTitleTextView() != null) {
                    ataVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
