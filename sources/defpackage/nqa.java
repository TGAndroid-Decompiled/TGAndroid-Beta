package defpackage;

import android.animation.ValueAnimator;
public final class nqa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nra b;
    public final tsa c;

    public nqa(tsa tsaVar, nra nraVar, byte b) {
        this.a = b;
        this.c = tsaVar;
        this.b = nraVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nra nraVar = this.b;
        tsa tsaVar = this.c;
        switch (b) {
            case 0:
                tsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nraVar.h.invalidate();
                return;
            default:
                tsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nraVar.h.invalidate();
                return;
        }
    }
}
