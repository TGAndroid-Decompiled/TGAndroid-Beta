package defpackage;

import android.animation.ValueAnimator;
public final class sa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ta b;
    public final h83 c;

    public sa(ta taVar, h83 h83Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = h83Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h83 h83Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h83Var.invalidate();
                return;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h83Var.invalidate();
                return;
        }
    }
}
