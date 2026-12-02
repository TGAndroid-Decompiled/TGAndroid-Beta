package defpackage;

import android.animation.ValueAnimator;
public final class pma implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ona b;
    public final uoa c;

    public pma(uoa uoaVar, ona onaVar, byte b) {
        this.a = b;
        this.c = uoaVar;
        this.b = onaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ona onaVar = this.b;
        uoa uoaVar = this.c;
        switch (b) {
            case 0:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                onaVar.h.invalidate();
                return;
            default:
                uoaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                onaVar.h.invalidate();
                return;
        }
    }
}
