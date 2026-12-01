package defpackage;

import android.animation.ValueAnimator;
public final class ui8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wi8 b;

    public ui8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.getClass();
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                return;
            default:
                wi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wi8Var.invalidate();
                return;
        }
    }
}
