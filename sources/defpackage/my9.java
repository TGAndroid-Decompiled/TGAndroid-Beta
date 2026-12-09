package defpackage;

import android.animation.ValueAnimator;
public final class my9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dz9 b;

    public my9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                dz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                dz9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz9Var.f.requestLayout();
                return;
            default:
                dz9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xta xtaVar = dz9Var.F;
                if (xtaVar.getTitleTextView() != null) {
                    xtaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
