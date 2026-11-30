package defpackage;

import android.animation.ValueAnimator;
public final class jtc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zuc b;

    public jtc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                zucVar.R0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zucVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zucVar.a1();
                return;
        }
    }
}
