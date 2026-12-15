package defpackage;

import android.animation.ValueAnimator;
public final class cx4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public cx4(Object obj, float f, float f2, float f3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        float f3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw4 zw4Var = ((jx4) obj).b;
                zw4Var.d = f3 * floatValue;
                zw4Var.e = f2 * floatValue;
                zw4Var.i = floatValue * f;
                return;
            case 1:
                zh5 zh5Var = (zh5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.z0 = jo4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zh5Var.s0 = f2 * floatValue2;
                zh5Var.t0 = f * floatValue2;
                zh5Var.invalidate();
                return;
            default:
                avc avcVar = (avc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                avcVar.f1 = jo4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                avcVar.Y0 = f2 * floatValue3;
                avcVar.Z0 = f * floatValue3;
                avcVar.s.invalidate();
                return;
        }
    }
}
