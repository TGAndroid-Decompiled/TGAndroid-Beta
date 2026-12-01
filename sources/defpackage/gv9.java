package defpackage;

import android.animation.ValueAnimator;
public final class gv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xv9 b;

    public gv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                xv9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                xv9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xv9Var.f.requestLayout();
                return;
            default:
                xv9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kqa kqaVar = xv9Var.F;
                if (kqaVar.getTitleTextView() != null) {
                    kqaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
