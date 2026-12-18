package defpackage;

import android.animation.ValueAnimator;
public final class sa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta b;
    public final k93 c;

    public sa(ta taVar, k93 k93Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = k93Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k93 k93Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k93Var.invalidate();
                return;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k93Var.invalidate();
                return;
        }
    }
}
