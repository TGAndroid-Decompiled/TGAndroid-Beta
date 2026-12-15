package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class f64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public f64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                h64 h64Var = (h64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = h64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = bm.U1(f2, f, floatValue);
                }
                h64Var.a();
                return;
            case 1:
                z05 z05Var = (z05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    z05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                k56 k56Var = (k56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k56Var.l1.a = hp2.f(floatValue2, ((Integer) obj).intValue(), i);
                g56 g56Var = k56Var.D0;
                if (g56Var != null) {
                    g56Var.invalidate();
                    return;
                }
                return;
            case 3:
                s58 s58Var = (s58) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s58Var.b1.a = hp2.f(floatValue3, ((Integer) obj).intValue(), i);
                o58 o58Var = s58Var.u0;
                if (o58Var != null) {
                    o58Var.invalidate();
                    return;
                }
                return;
            default:
                ((rqa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((upa) obj).invalidate();
                return;
        }
    }

    public f64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
