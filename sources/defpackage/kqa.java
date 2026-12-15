package defpackage;

import android.animation.ValueAnimator;
public final class kqa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kra b;
    public final qsa c;

    public kqa(qsa qsaVar, kra kraVar, byte b) {
        this.a = b;
        this.c = qsaVar;
        this.b = kraVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kra kraVar = this.b;
        qsa qsaVar = this.c;
        switch (b) {
            case 0:
                qsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kraVar.h.invalidate();
                return;
            default:
                qsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kraVar.h.invalidate();
                return;
        }
    }
}
