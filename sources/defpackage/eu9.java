package defpackage;

import android.animation.ValueAnimator;
public final class eu9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vu9 b;

    public eu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                vu9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                vu9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu9Var.f.requestLayout();
                return;
            default:
                vu9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cpa cpaVar = vu9Var.F;
                if (cpaVar.getTitleTextView() != null) {
                    cpaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
