package defpackage;

import android.animation.ValueAnimator;
public final class sa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta b;
    public final fa3 c;

    public sa(ta taVar, fa3 fa3Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = fa3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fa3 fa3Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fa3Var.invalidate();
                return;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fa3Var.invalidate();
                return;
        }
    }
}
