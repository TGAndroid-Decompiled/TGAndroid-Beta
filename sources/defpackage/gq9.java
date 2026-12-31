package defpackage;

import android.animation.ValueAnimator;
public final class gq9 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jq9 b;

    public gq9(jq9 jq9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jq9Var.g();
                return;
            default:
                jq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jq9Var.g();
                return;
        }
    }
}
