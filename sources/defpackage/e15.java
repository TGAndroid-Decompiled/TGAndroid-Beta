package defpackage;

import android.animation.ValueAnimator;
public final class e15 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public e15(Object obj, float f, float f2, float f3, byte b) {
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
                b15 b15Var = ((m15) obj).b;
                b15Var.d = f3 * floatValue;
                b15Var.e = f2 * floatValue;
                b15Var.i = floatValue * f;
                return;
            case 1:
                sm5 sm5Var = (sm5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5Var.C0 = nk4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                sm5Var.v0 = f2 * floatValue2;
                sm5Var.w0 = f * floatValue2;
                sm5Var.invalidate();
                return;
            default:
                i5d i5dVar = (i5d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5dVar.i1 = nk4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                i5dVar.b1 = f2 * floatValue3;
                i5dVar.c1 = f * floatValue3;
                i5dVar.s.invalidate();
                return;
        }
    }
}
