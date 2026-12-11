package defpackage;

import android.animation.ValueAnimator;
public final class dy9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uy9 b;

    public dy9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                uy9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                uy9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy9Var.f.requestLayout();
                return;
            default:
                uy9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qta qtaVar = uy9Var.F;
                if (qtaVar.getTitleTextView() != null) {
                    qtaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
