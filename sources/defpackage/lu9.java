package defpackage;

import android.animation.ValueAnimator;
public final class lu9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ou9 b;

    public lu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                ou9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ou9Var.g();
                return;
            default:
                ou9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ou9Var.g();
                return;
        }
    }
}
