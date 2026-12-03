package defpackage;

import android.animation.ValueAnimator;
public final class uv4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public uv4(Object obj, float f, float f2, float f3, byte b) {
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
                rv4 rv4Var = ((bw4) obj).b;
                rv4Var.d = f3 * floatValue;
                rv4Var.e = f2 * floatValue;
                rv4Var.i = floatValue * f;
                return;
            case 1:
                if5 if5Var = (if5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.z0 = en4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                if5Var.s0 = f2 * floatValue2;
                if5Var.t0 = f * floatValue2;
                if5Var.invalidate();
                return;
            default:
                qqc qqcVar = (qqc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qqcVar.f1 = en4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                qqcVar.Y0 = f2 * floatValue3;
                qqcVar.Z0 = f * floatValue3;
                qqcVar.s.invalidate();
                return;
        }
    }
}
