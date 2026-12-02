package defpackage;

import android.animation.ValueAnimator;
public final class m76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final p76 b;
    public final o76 c;

    public m76(p76 p76Var, o76 o76Var, byte b) {
        this.a = b;
        this.b = p76Var;
        this.c = o76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o76 o76Var = this.c;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                o76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p76Var.invalidate();
                return;
            default:
                p76Var.getClass();
                o76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p76Var.invalidate();
                return;
        }
    }
}
