package defpackage;

import android.animation.ValueAnimator;
public final class dqd implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final eqd b;

    public dqd(eqd eqdVar, byte b) {
        this.a = b;
        this.b = eqdVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eqd eqdVar = this.b;
        switch (b) {
            case 0:
                eqdVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                return;
            case 1:
                eqdVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                return;
            case 2:
                eqdVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.invalidate();
                return;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.s = floatValue;
                eqdVar.x = (int) ((eqdVar.h * floatValue) + 0.0f);
                eqdVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eqdVar.w = floatValue2;
                int i = eqdVar.r;
                eqdVar.y = i + ((int) Math.ceil((eqdVar.n - i) * floatValue2));
                eqdVar.invalidate();
                return;
        }
    }
}
