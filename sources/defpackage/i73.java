package defpackage;

import android.animation.ValueAnimator;
public final class i73 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final n73 b;

    public i73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                n73Var.getClass();
                n73Var.a.setAlpha(1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                n73Var.a.invalidate();
                return;
        }
    }
}
