package defpackage;

import android.animation.ValueAnimator;
public final class ft9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wt9 b;

    public ft9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                wt9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                wt9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wt9Var.f.requestLayout();
                return;
            default:
                wt9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eoa eoaVar = wt9Var.F;
                if (eoaVar.getTitleTextView() != null) {
                    eoaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
