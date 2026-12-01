package defpackage;

import android.animation.ValueAnimator;
public final class dv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final uv9 b;

    public dv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                uv9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                uv9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uv9Var.f.requestLayout();
                return;
            default:
                uv9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hqa hqaVar = uv9Var.F;
                if (hqaVar.getTitleTextView() != null) {
                    hqaVar.getTitleTextView().invalidate();
                    return;
                }
                return;
        }
    }
}
