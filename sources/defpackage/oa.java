package defpackage;

import android.animation.ValueAnimator;
public final class oa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pa b;
    public final s63 c;

    public oa(pa paVar, s63 s63Var, byte b) {
        this.a = b;
        this.b = paVar;
        this.c = s63Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s63 s63Var = this.c;
        pa paVar = this.b;
        switch (b) {
            case 0:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s63Var.invalidate();
                return;
            default:
                paVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s63Var.invalidate();
                return;
        }
    }
}
