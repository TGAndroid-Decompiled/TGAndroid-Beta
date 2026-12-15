package defpackage;

import android.animation.ValueAnimator;
public final class kv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nv9 b;

    public kv9(nv9 nv9Var, byte b) {
        this.a = b;
        this.b = nv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nv9 nv9Var = this.b;
        switch (b) {
            case 0:
                nv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv9Var.g();
                return;
            default:
                nv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv9Var.g();
                return;
        }
    }
}
