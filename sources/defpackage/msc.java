package defpackage;

import android.animation.ValueAnimator;
public final class msc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nsc b;

    public msc(nsc nscVar, byte b) {
        this.a = b;
        this.b = nscVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nsc nscVar = this.b;
        switch (b) {
            case 0:
                nscVar.getClass();
                nscVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.a(nscVar.S, nscVar.T);
                return;
            default:
                nscVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nscVar.invalidate();
                return;
        }
    }
}
