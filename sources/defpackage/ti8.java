package defpackage;

import android.animation.ValueAnimator;
public final class ti8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vi8 b;

    public ti8(vi8 vi8Var, byte b) {
        this.a = b;
        this.b = vi8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vi8 vi8Var = this.b;
        switch (b) {
            case 0:
                vi8Var.getClass();
                vi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi8Var.invalidate();
                return;
            default:
                vi8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vi8Var.invalidate();
                return;
        }
    }
}
