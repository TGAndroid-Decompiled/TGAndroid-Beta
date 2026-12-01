package defpackage;

import android.animation.ValueAnimator;
public final class hr9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kr9 b;

    public hr9(kr9 kr9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr9Var.g();
                return;
            default:
                kr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr9Var.g();
                return;
        }
    }
}
