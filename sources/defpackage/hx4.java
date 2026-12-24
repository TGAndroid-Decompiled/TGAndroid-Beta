package defpackage;

import android.animation.ValueAnimator;
public final class hx4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public hx4(Object obj, float f, float f2, float f3, byte b) {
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
                ex4 ex4Var = ((ox4) obj).b;
                ex4Var.d = f3 * floatValue;
                ex4Var.e = f2 * floatValue;
                ex4Var.i = floatValue * f;
                return;
            case 1:
                ki5 ki5Var = (ki5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.z0 = ho4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                ki5Var.s0 = f2 * floatValue2;
                ki5Var.t0 = f * floatValue2;
                ki5Var.invalidate();
                return;
            default:
                hyc hycVar = (hyc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hycVar.f1 = ho4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                hycVar.Y0 = f2 * floatValue3;
                hycVar.Z0 = f * floatValue3;
                hycVar.s.invalidate();
                return;
        }
    }
}
