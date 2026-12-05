package defpackage;

import android.animation.ValueAnimator;
public final class cw4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public cw4(Object obj, float f, float f2, float f3, byte b) {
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
                zv4 zv4Var = ((jw4) obj).b;
                zv4Var.d = f3 * floatValue;
                zv4Var.e = f2 * floatValue;
                zv4Var.i = floatValue * f;
                return;
            case 1:
                pf5 pf5Var = (pf5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.z0 = tg4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                pf5Var.s0 = f2 * floatValue2;
                pf5Var.t0 = f * floatValue2;
                pf5Var.invalidate();
                return;
            default:
                esc escVar = (esc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                escVar.f1 = tg4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                escVar.Y0 = f2 * floatValue3;
                escVar.Z0 = f * floatValue3;
                escVar.s.invalidate();
                return;
        }
    }
}
