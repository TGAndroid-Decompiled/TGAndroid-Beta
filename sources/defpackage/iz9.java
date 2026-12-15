package defpackage;

import android.animation.ValueAnimator;
public final class iz9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zz9 b;

    public iz9(zz9 zz9Var, byte b) {
        this.a = b;
        this.b = zz9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zz9 zz9Var = this.b;
        switch (b) {
            case 0:
                zz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                zz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                zz9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz9Var.f.requestLayout();
                return;
            default:
                zz9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yua yuaVar = zz9Var.F;
                if (yuaVar.getTitleTextView() != null) {
                    yuaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
