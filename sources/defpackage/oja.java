package defpackage;

import android.animation.ValueAnimator;
public final class oja implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nka b;
    public final sla c;

    public oja(sla slaVar, nka nkaVar, byte b) {
        this.a = b;
        this.c = slaVar;
        this.b = nkaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nka nkaVar = this.b;
        sla slaVar = this.c;
        switch (b) {
            case 0:
                slaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nkaVar.h.invalidate();
                return;
            default:
                slaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nkaVar.h.invalidate();
                return;
        }
    }
}
