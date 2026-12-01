package defpackage;

import android.animation.ValueAnimator;
public final class ufb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final rgb b;

    public ufb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.d1.m();
                return;
            default:
                rgbVar.n0();
                return;
        }
    }
}
