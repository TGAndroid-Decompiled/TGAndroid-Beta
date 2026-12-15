package defpackage;

import android.animation.ValueAnimator;
public final class hqa implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gra b;
    public final nsa c;

    public hqa(nsa nsaVar, gra graVar, byte b) {
        this.a = b;
        this.c = nsaVar;
        this.b = graVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gra graVar = this.b;
        nsa nsaVar = this.c;
        switch (b) {
            case 0:
                nsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                graVar.h.invalidate();
                return;
            default:
                nsaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                graVar.h.invalidate();
                return;
        }
    }
}
