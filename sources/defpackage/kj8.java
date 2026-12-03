package defpackage;

import android.animation.ValueAnimator;
public final class kj8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mj8 b;

    public kj8(mj8 mj8Var, byte b) {
        this.a = b;
        this.b = mj8Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mj8 mj8Var = this.b;
        switch (b) {
            case 0:
                mj8Var.getClass();
                mj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mj8Var.invalidate();
                return;
            default:
                mj8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mj8Var.invalidate();
                return;
        }
    }
}
