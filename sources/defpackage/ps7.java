package defpackage;

import android.animation.ValueAnimator;
public final class ps7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nt7 b;

    public ps7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt7Var.f2();
                return;
            default:
                nt7Var.q1();
                return;
        }
    }
}
