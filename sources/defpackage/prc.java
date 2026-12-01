package defpackage;

import android.animation.ValueAnimator;
public final class prc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qrc b;

    public prc(qrc qrcVar, byte b) {
        this.a = b;
        this.b = qrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qrc qrcVar = this.b;
        switch (b) {
            case 0:
                qrcVar.getClass();
                qrcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrcVar.a(qrcVar.S, qrcVar.T);
                return;
            default:
                qrcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qrcVar.invalidate();
                return;
        }
    }
}
