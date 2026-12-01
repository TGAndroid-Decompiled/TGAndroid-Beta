package defpackage;

import android.animation.ValueAnimator;
public final class r66 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final u66 b;
    public final t66 c;

    public r66(u66 u66Var, t66 t66Var, byte b) {
        this.a = b;
        this.b = u66Var;
        this.c = t66Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t66 t66Var = this.c;
        u66 u66Var = this.b;
        switch (b) {
            case 0:
                t66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u66Var.invalidate();
                return;
            default:
                u66Var.getClass();
                t66Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u66Var.invalidate();
                return;
        }
    }
}
