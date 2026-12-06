package defpackage;

import android.animation.ValueAnimator;
public final class b86 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final e86 b;
    public final d86 c;

    public b86(e86 e86Var, d86 d86Var, byte b) {
        this.a = b;
        this.b = e86Var;
        this.c = d86Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d86 d86Var = this.c;
        e86 e86Var = this.b;
        switch (b) {
            case 0:
                d86Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e86Var.invalidate();
                return;
            default:
                e86Var.getClass();
                d86Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e86Var.invalidate();
                return;
        }
    }
}
