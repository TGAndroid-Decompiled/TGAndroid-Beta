package defpackage;

import android.animation.ValueAnimator;
public final class tcb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final adb b;
    public final float c;
    public final float d;

    public tcb(adb adbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = adbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        adb adbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adbVar.setScrollY((int) ol.S1(f2, 0.0f, floatValue));
                zcb zcbVar = adbVar.b0;
                zcbVar.x = ol.S1(f, 0.0f, floatValue);
                zcbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                adbVar.setScrollY((int) ol.S1(f2, Math.min((adbVar.getMeasuredHeight() - adbVar.u0) - ol.M(64.0f), adbVar.r0.getBottom() - adbVar.getMeasuredHeight()), floatValue2));
                zcb zcbVar2 = adbVar.b0;
                zcbVar2.x = ol.S1(f, 1.0f, floatValue2);
                zcbVar2.invalidate();
                return;
        }
    }
}
