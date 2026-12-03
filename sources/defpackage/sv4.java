package defpackage;

import android.animation.ValueAnimator;
public final class sv4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public sv4(Object obj, float f, float f2, float f3, byte b) {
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
                pv4 pv4Var = ((zv4) obj).b;
                pv4Var.d = f3 * floatValue;
                pv4Var.e = f2 * floatValue;
                pv4Var.i = floatValue * f;
                return;
            case 1:
                gf5 gf5Var = (gf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf5Var.z0 = ig4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                gf5Var.s0 = f2 * floatValue2;
                gf5Var.t0 = f * floatValue2;
                gf5Var.invalidate();
                return;
            default:
                pqc pqcVar = (pqc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pqcVar.f1 = ig4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                pqcVar.Y0 = f2 * floatValue3;
                pqcVar.Z0 = f * floatValue3;
                pqcVar.s.invalidate();
                return;
        }
    }
}
