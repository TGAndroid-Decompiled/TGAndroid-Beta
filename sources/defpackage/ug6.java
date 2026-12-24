package defpackage;

import android.animation.ValueAnimator;
public final class ug6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xg6 b;
    public final wg6 c;

    public ug6(xg6 xg6Var, wg6 wg6Var, byte b) {
        this.a = b;
        this.b = xg6Var;
        this.c = wg6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wg6 wg6Var = this.c;
        xg6 xg6Var = this.b;
        switch (b) {
            case 0:
                wg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg6Var.invalidate();
                return;
            default:
                xg6Var.getClass();
                wg6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg6Var.invalidate();
                return;
        }
    }
}
