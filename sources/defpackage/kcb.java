package defpackage;

import android.animation.ValueAnimator;
public final class kcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ncb b;

    public kcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncbVar.invalidate();
                return;
            case 1:
                ncbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                ncbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncbVar.invalidate();
                return;
        }
    }
}
