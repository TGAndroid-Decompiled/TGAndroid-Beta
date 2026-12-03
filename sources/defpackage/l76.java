package defpackage;

import android.animation.ValueAnimator;
public final class l76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final o76 b;
    public final n76 c;

    public l76(o76 o76Var, n76 n76Var, byte b) {
        this.a = b;
        this.b = o76Var;
        this.c = n76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n76 n76Var = this.c;
        o76 o76Var = this.b;
        switch (b) {
            case 0:
                n76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o76Var.invalidate();
                return;
            default:
                o76Var.getClass();
                n76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o76Var.invalidate();
                return;
        }
    }
}
