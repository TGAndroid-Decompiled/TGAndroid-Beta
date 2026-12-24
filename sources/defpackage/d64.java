package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class d64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public d64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        Object obj = this.d;
        int i = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                f64 f64Var = (f64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = f64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = bm.V1(f2, f, floatValue);
                }
                f64Var.a();
                return;
            case 1:
                i15 i15Var = (i15) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    i15Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                y56 y56Var = (y56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y56Var.m1.a = fp2.f(floatValue2, ((Integer) obj).intValue(), i);
                u56 u56Var = y56Var.D0;
                if (u56Var != null) {
                    u56Var.invalidate();
                    return;
                }
                return;
            case 3:
                l78 l78Var = (l78) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l78Var.d1.a = fp2.f(floatValue3, ((Integer) obj).intValue(), i);
                t68 t68Var = l78Var.u0;
                if (t68Var != null) {
                    t68Var.invalidate();
                    return;
                }
                return;
            default:
                ((lsa) obj2).e.C1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((tra) obj).invalidate();
                return;
        }
    }

    public d64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
