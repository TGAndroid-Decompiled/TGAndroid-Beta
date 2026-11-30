package defpackage;

import android.animation.ValueAnimator;
public final class oa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pa b;
    public final v53 c;

    public oa(pa paVar, v53 v53Var, byte b) {
        this.a = b;
        this.b = paVar;
        this.c = v53Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v53 v53Var = this.c;
        pa paVar = this.b;
        switch (b) {
            case 0:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                v53Var.invalidate();
                return;
            default:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                v53Var.invalidate();
                return;
        }
    }
}
