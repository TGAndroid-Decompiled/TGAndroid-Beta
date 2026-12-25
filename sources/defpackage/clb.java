package defpackage;

import android.animation.ValueAnimator;
public final class clb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final flb b;

    public clb(flb flbVar, byte b) {
        this.a = b;
        this.b = flbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        flb flbVar = this.b;
        switch (b) {
            case 0:
                flbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flbVar.invalidate();
                return;
            case 1:
                flbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                flbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                flbVar.invalidate();
                return;
        }
    }
}
