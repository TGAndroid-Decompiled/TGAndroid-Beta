package defpackage;

import android.animation.ValueAnimator;
public final class qma implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pna b;
    public final uoa c;

    public qma(uoa uoaVar, pna pnaVar, byte b) {
        this.a = b;
        this.c = uoaVar;
        this.b = pnaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pna pnaVar = this.b;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnaVar.h.invalidate();
                return;
            default:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pnaVar.h.invalidate();
                return;
        }
    }
}
