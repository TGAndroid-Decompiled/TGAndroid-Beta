package defpackage;

import android.animation.ValueAnimator;
public final class oma implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nna b;
    public final toa c;

    public oma(toa toaVar, nna nnaVar, byte b) {
        this.a = b;
        this.c = toaVar;
        this.b = nnaVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nna nnaVar = this.b;
        toa toaVar = this.c;
        switch (b) {
            case 0:
                toaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nnaVar.h.invalidate();
                return;
            default:
                toaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nnaVar.h.invalidate();
                return;
        }
    }
}
