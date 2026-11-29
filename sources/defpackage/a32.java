package defpackage;

import android.animation.ValueAnimator;
public final class a32 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final k32 b;

    public a32(k32 k32Var, byte b) {
        this.a = b;
        this.b = k32Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k32 k32Var = this.b;
        switch (b) {
            case 0:
                k32Var.J.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ox0 ox0Var = k32Var.n;
                if (ox0Var.getWebView() != null) {
                    ox0Var.getWebView().setScrollY(intValue);
                    return;
                }
                return;
        }
    }
}
