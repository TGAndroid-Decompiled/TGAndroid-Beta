package defpackage;

import android.animation.ValueAnimator;
public final class la6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final oa6 b;
    public final na6 c;

    public la6(oa6 oa6Var, na6 na6Var, byte b) {
        this.a = b;
        this.b = oa6Var;
        this.c = na6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        na6 na6Var = this.c;
        oa6 oa6Var = this.b;
        switch (b) {
            case 0:
                na6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa6Var.invalidate();
                return;
            default:
                oa6Var.getClass();
                na6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oa6Var.invalidate();
                return;
        }
    }
}
