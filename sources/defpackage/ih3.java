package defpackage;

import android.animation.ValueAnimator;
public final class ih3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final sh3 b;

    public ih3(sh3 sh3Var, byte b) {
        this.a = b;
        this.b = sh3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sh3 sh3Var = this.b;
        switch (b) {
            case 0:
                sh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                return;
            case 1:
                sh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                return;
            default:
                sh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sh3Var.invalidate();
                return;
        }
    }
}
