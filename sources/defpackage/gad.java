package defpackage;

import android.animation.ValueAnimator;
public final class gad implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final vbd b;

    public gad(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                vbdVar.a1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                vbdVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vbdVar.j1();
                return;
        }
    }
}
