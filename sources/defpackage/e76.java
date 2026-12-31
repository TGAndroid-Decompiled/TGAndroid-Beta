package defpackage;

import android.animation.ValueAnimator;
public final class e76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final h76 b;
    public final g76 c;

    public e76(h76 h76Var, g76 g76Var, byte b) {
        this.a = b;
        this.b = h76Var;
        this.c = g76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g76 g76Var = this.c;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                g76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h76Var.invalidate();
                return;
            default:
                h76Var.getClass();
                g76Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h76Var.invalidate();
                return;
        }
    }
}
