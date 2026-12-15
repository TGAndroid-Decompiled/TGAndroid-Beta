package defpackage;

import android.animation.ValueAnimator;
public final class os7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mt7 b;

    public os7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt7Var.f2();
                return;
            default:
                mt7Var.q1();
                return;
        }
    }
}
