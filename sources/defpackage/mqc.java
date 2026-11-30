package defpackage;

import android.animation.ValueAnimator;
public final class mqc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nqc b;

    public mqc(nqc nqcVar, byte b) {
        this.a = b;
        this.b = nqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nqc nqcVar = this.b;
        switch (b) {
            case 0:
                nqcVar.getClass();
                nqcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqcVar.a(nqcVar.S, nqcVar.T);
                return;
            default:
                nqcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqcVar.invalidate();
                return;
        }
    }
}
