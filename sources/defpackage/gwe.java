package defpackage;

import android.animation.ValueAnimator;
public final class gwe implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final iwe b;

    public gwe(iwe iweVar, byte b) {
        this.a = b;
        this.b = iweVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        iwe iweVar = this.b;
        switch (b) {
            case 0:
                zc zcVar = iweVar.f;
                zcVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.invalidate();
                return;
            default:
                iweVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iweVar.h();
                return;
        }
    }
}
