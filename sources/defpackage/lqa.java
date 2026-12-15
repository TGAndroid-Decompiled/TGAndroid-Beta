package defpackage;

import android.animation.ValueAnimator;
public final class lqa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lra b;
    public final rsa c;

    public lqa(rsa rsaVar, lra lraVar, byte b) {
        this.a = b;
        this.c = rsaVar;
        this.b = lraVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lra lraVar = this.b;
        rsa rsaVar = this.c;
        switch (b) {
            case 0:
                rsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lraVar.h.invalidate();
                return;
            default:
                rsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lraVar.h.invalidate();
                return;
        }
    }
}
