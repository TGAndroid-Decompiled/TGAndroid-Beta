package defpackage;

import android.animation.ValueAnimator;
public final class kw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public kw4(Object obj, float f, float f2, float f3, byte b) {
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
                hw4 hw4Var = ((rw4) obj).b;
                hw4Var.d = f3 * floatValue;
                hw4Var.e = f2 * floatValue;
                hw4Var.i = floatValue * f;
                return;
            case 1:
                zg5 zg5Var = (zg5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg5Var.z0 = ah4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                zg5Var.s0 = f2 * floatValue2;
                zg5Var.t0 = f * floatValue2;
                zg5Var.invalidate();
                return;
            default:
                vsc vscVar = (vsc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vscVar.f1 = ah4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                vscVar.Y0 = f2 * floatValue3;
                vscVar.Z0 = f * floatValue3;
                vscVar.s.invalidate();
                return;
        }
    }
}
