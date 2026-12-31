package defpackage;

import android.animation.ValueAnimator;
public final class sa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta b;
    public final u53 c;

    public sa(ta taVar, u53 u53Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = u53Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u53 u53Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u53Var.invalidate();
                return;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u53Var.invalidate();
                return;
        }
    }
}
