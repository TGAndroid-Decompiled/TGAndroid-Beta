package defpackage;

import android.animation.ValueAnimator;
public final class swb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final twb b;

    public swb(twb twbVar, byte b) {
        this.a = b;
        this.b = twbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        twb twbVar = this.b;
        switch (b) {
            case 0:
                twbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                return;
            case 1:
                twbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                return;
            case 2:
                twbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.s = floatValue;
                twbVar.x = (int) ((twbVar.h * floatValue) + 0.0f);
                twbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twbVar.w = floatValue2;
                int i = twbVar.r;
                twbVar.y = i + ((int) Math.ceil((twbVar.n - i) * floatValue2));
                twbVar.invalidate();
                return;
        }
    }
}
