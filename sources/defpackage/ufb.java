package defpackage;

import android.animation.ValueAnimator;
public final class ufb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final xfb b;

    public ufb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                jgb jgbVar = xfbVar.y0;
                jgbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.V();
                return;
            default:
                jgb jgbVar2 = xfbVar.y0;
                jgbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar2.V();
                return;
        }
    }
}
