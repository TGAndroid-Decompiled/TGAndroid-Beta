package defpackage;

import android.animation.ValueAnimator;
public final class sa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta b;
    public final ma3 c;

    public sa(ta taVar, ma3 ma3Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = ma3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ma3 ma3Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ma3Var.invalidate();
                return;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ma3Var.invalidate();
                return;
        }
    }
}
