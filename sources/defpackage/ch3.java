package defpackage;

import android.animation.ValueAnimator;
public final class ch3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mh3 b;

    public ch3(mh3 mh3Var, byte b) {
        this.a = b;
        this.b = mh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mh3 mh3Var = this.b;
        switch (b) {
            case 0:
                mh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                return;
            case 1:
                mh3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                return;
            default:
                mh3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh3Var.invalidate();
                return;
        }
    }
}
