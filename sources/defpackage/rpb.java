package defpackage;

import android.animation.ValueAnimator;
public final class rpb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ypb b;
    public final float c;
    public final float d;

    public rpb(ypb ypbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = ypbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        ypb ypbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypbVar.setScrollY((int) cn.V1(f2, 0.0f, floatValue));
                xpb xpbVar = ypbVar.e0;
                xpbVar.x = cn.V1(f, 0.0f, floatValue);
                xpbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ypbVar.setScrollY((int) cn.V1(f2, Math.min((ypbVar.getMeasuredHeight() - ypbVar.x0) - cn.M(64.0f), ypbVar.u0.getBottom() - ypbVar.getMeasuredHeight()), floatValue2));
                xpb xpbVar2 = ypbVar.e0;
                xpbVar2.x = cn.V1(f, 1.0f, floatValue2);
                xpbVar2.invalidate();
                return;
        }
    }
}
