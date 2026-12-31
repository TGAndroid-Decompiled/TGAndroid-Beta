package defpackage;

import android.animation.ValueAnimator;
public final class ru9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ev9 b;

    public ru9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ev9Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                poa poaVar = ev9Var.I;
                if (poaVar.getTitleTextView() != null) {
                    poaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
            case 2:
                ev9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ev9Var.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev9Var.f.requestLayout();
                return;
        }
    }
}
