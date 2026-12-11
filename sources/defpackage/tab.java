package defpackage;

import android.animation.ValueAnimator;
public final class tab implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final wab b;

    public tab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wabVar.invalidate();
                return;
            case 1:
                wabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                wabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wabVar.invalidate();
                return;
        }
    }
}
