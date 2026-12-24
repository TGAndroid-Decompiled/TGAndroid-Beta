package defpackage;

import android.animation.ValueAnimator;
public final class uib implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final bjb b;
    public final float c;
    public final float d;

    public uib(bjb bjbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = bjbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.setScrollY((int) bm.V1(f2, 0.0f, floatValue));
                ajb ajbVar = bjbVar.b0;
                ajbVar.x = bm.V1(f, 0.0f, floatValue);
                ajbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bjbVar.setScrollY((int) bm.V1(f2, Math.min((bjbVar.getMeasuredHeight() - bjbVar.u0) - bm.M(64.0f), bjbVar.r0.getBottom() - bjbVar.getMeasuredHeight()), floatValue2));
                ajb ajbVar2 = bjbVar.b0;
                ajbVar2.x = bm.V1(f, 1.0f, floatValue2);
                ajbVar2.invalidate();
                return;
        }
    }
}
