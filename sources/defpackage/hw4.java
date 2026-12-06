package defpackage;

import android.animation.ValueAnimator;
public final class hw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public hw4(Object obj, float f, float f2, float f3, byte b) {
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
                ew4 ew4Var = ((ow4) obj).b;
                ew4Var.d = f3 * floatValue;
                ew4Var.e = f2 * floatValue;
                ew4Var.i = floatValue * f;
                return;
            case 1:
                vf5 vf5Var = (vf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.z0 = xg4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                vf5Var.s0 = f2 * floatValue2;
                vf5Var.t0 = f * floatValue2;
                vf5Var.invalidate();
                return;
            default:
                msc mscVar = (msc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mscVar.f1 = xg4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                mscVar.Y0 = f2 * floatValue3;
                mscVar.Z0 = f * floatValue3;
                mscVar.s.invalidate();
                return;
        }
    }
}
