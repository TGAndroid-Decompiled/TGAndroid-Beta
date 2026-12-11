package defpackage;

import android.animation.ValueAnimator;
public final class ifb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final pfb b;
    public final float c;
    public final float d;

    public ifb(pfb pfbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = pfbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        pfb pfbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pfbVar.setScrollY((int) am.U1(f2, 0.0f, floatValue));
                ofb ofbVar = pfbVar.b0;
                ofbVar.x = am.U1(f, 0.0f, floatValue);
                ofbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pfbVar.setScrollY((int) am.U1(f2, Math.min((pfbVar.getMeasuredHeight() - pfbVar.u0) - am.M(64.0f), pfbVar.r0.getBottom() - pfbVar.getMeasuredHeight()), floatValue2));
                ofb ofbVar2 = pfbVar.b0;
                ofbVar2.x = am.U1(f, 1.0f, floatValue2);
                ofbVar2.invalidate();
                return;
        }
    }
}
