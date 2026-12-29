package defpackage;

import android.animation.ValueAnimator;
public final class sgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zgb b;
    public final float c;
    public final float d;

    public sgb(zgb zgbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = zgbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        zgb zgbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zgbVar.setScrollY((int) nm.V1(f2, 0.0f, floatValue));
                ygb ygbVar = zgbVar.e0;
                ygbVar.x = nm.V1(f, 0.0f, floatValue);
                ygbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zgbVar.setScrollY((int) nm.V1(f2, Math.min((zgbVar.getMeasuredHeight() - zgbVar.x0) - nm.M(64.0f), zgbVar.u0.getBottom() - zgbVar.getMeasuredHeight()), floatValue2));
                ygb ygbVar2 = zgbVar.e0;
                ygbVar2.x = nm.V1(f, 1.0f, floatValue2);
                ygbVar2.invalidate();
                return;
        }
    }
}
