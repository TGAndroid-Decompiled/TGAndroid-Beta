package defpackage;

import android.animation.ValueAnimator;
public final class fx9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wx9 b;

    public fx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                wx9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                wx9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx9Var.f.requestLayout();
                return;
            default:
                wx9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsa nsaVar = wx9Var.F;
                if (nsaVar.getTitleTextView() != null) {
                    nsaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
