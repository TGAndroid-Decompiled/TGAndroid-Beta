package defpackage;

import android.animation.ValueAnimator;
public final class avc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bvc b;

    public avc(bvc bvcVar, byte b) {
        this.a = b;
        this.b = bvcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bvc bvcVar = this.b;
        switch (b) {
            case 0:
                bvcVar.getClass();
                bvcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.a(bvcVar.S, bvcVar.T);
                return;
            default:
                bvcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.invalidate();
                return;
        }
    }
}
