package defpackage;

import android.animation.ValueAnimator;
public final class phe implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qhe b;

    public phe(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                return;
            case 1:
                qheVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                return;
            case 2:
                qheVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.s = floatValue;
                qheVar.x = (int) ((qheVar.h * floatValue) + 0.0f);
                qheVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qheVar.w = floatValue2;
                int i = qheVar.r;
                qheVar.y = i + ((int) Math.ceil((qheVar.n - i) * floatValue2));
                qheVar.invalidate();
                return;
        }
    }
}
