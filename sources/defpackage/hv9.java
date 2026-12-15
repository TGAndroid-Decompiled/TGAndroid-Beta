package defpackage;

import android.animation.ValueAnimator;
public final class hv9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kv9 b;

    public hv9(kv9 kv9Var, byte b) {
        this.a = b;
        this.b = kv9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kv9 kv9Var = this.b;
        switch (b) {
            case 0:
                kv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kv9Var.g();
                return;
            default:
                kv9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kv9Var.g();
                return;
        }
    }
}
