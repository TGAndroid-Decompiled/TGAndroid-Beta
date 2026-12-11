package defpackage;

import android.animation.ValueAnimator;
public final class ra implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sa b;
    public final t73 c;

    public ra(sa saVar, t73 t73Var, byte b) {
        this.a = b;
        this.b = saVar;
        this.c = t73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t73 t73Var = this.c;
        sa saVar = this.b;
        switch (b) {
            case 0:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t73Var.invalidate();
                return;
            default:
                saVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                t73Var.invalidate();
                return;
        }
    }
}
