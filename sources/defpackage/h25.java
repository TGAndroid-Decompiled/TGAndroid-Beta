package defpackage;

import android.animation.ValueAnimator;
public final class h25 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final Object e;

    public h25(Object obj, float f, float f2, float f3, byte b) {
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
                e25 e25Var = ((o25) obj).b;
                e25Var.d = f3 * floatValue;
                e25Var.e = f2 * floatValue;
                e25Var.i = floatValue * f;
                return;
            case 1:
                vn5 vn5Var = (vn5) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn5Var.C0 = pl4.z(1.0f, floatValue2, 1.0f, f3 * floatValue2);
                vn5Var.v0 = f2 * floatValue2;
                vn5Var.w0 = f * floatValue2;
                vn5Var.invalidate();
                return;
            default:
                h6d h6dVar = (h6d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6dVar.i1 = pl4.z(1.0f, floatValue3, 1.0f, f3 * floatValue3);
                h6dVar.b1 = f2 * floatValue3;
                h6dVar.c1 = f * floatValue3;
                h6dVar.s.invalidate();
                return;
        }
    }
}
