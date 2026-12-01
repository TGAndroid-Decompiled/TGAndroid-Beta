package defpackage;

import android.animation.ValueAnimator;
public final class av4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public av4(Object obj, float f, float f2, float f3, byte b) {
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
                xu4 xu4Var = ((hv4) obj).b;
                xu4Var.d = f3 * floatValue;
                xu4Var.e = f2 * floatValue;
                xu4Var.i = floatValue * f;
                return;
            case 1:
                ne5 ne5Var = (ne5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.z0 = of4.A(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                ne5Var.s0 = f2 * floatValue2;
                ne5Var.t0 = f * floatValue2;
                ne5Var.invalidate();
                return;
            default:
                spc spcVar = (spc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                spcVar.f1 = of4.A(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                spcVar.Y0 = f2 * floatValue3;
                spcVar.Z0 = f * floatValue3;
                spcVar.s.invalidate();
                return;
        }
    }
}
