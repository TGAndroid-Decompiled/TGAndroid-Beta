package defpackage;

import android.animation.ValueAnimator;
public final class ha6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ka6 b;
    public final ja6 c;

    public ha6(ka6 ka6Var, ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ka6Var;
        this.c = ja6Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ja6 ja6Var = this.c;
        ka6 ka6Var = this.b;
        switch (b) {
            case 0:
                ja6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka6Var.invalidate();
                return;
            default:
                ka6Var.getClass();
                ja6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ka6Var.invalidate();
                return;
        }
    }
}
