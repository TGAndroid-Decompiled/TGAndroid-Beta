package defpackage;

import android.animation.ValueAnimator;
public final class ppb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final qpb b;

    public ppb(qpb qpbVar, byte b) {
        this.a = b;
        this.b = qpbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qpb qpbVar = this.b;
        switch (b) {
            case 0:
                qpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                return;
            case 1:
                qpbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                return;
            case 2:
                qpbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.s = floatValue;
                qpbVar.x = (int) ((qpbVar.h * floatValue) + 0.0f);
                qpbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qpbVar.w = floatValue2;
                int i = qpbVar.r;
                qpbVar.y = i + ((int) Math.ceil((qpbVar.n - i) * floatValue2));
                qpbVar.invalidate();
                return;
        }
    }
}
