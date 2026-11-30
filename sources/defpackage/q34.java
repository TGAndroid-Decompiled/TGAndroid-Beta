package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class q34 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public q34(ala alaVar, int i, dka dkaVar) {
        this.a = (byte) 3;
        this.c = alaVar;
        this.b = i;
        this.d = dkaVar;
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
                s34 s34Var = (s34) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = s34Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = hl.S1(f2, f, floatValue);
                }
                s34Var.a();
                return;
            case 1:
                b16 b16Var = (b16) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b16Var.A1.a = fn2.f(floatValue2, ((Integer) obj).intValue(), i);
                x06 x06Var = b16Var.S0;
                if (x06Var != null) {
                    x06Var.invalidate();
                    return;
                }
                return;
            case 2:
                h08 h08Var = (h08) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h08Var.q1.a = fn2.f(floatValue3, ((Integer) obj).intValue(), i);
                d08 d08Var = h08Var.J0;
                if (d08Var != null) {
                    d08Var.invalidate();
                    return;
                }
                return;
            default:
                ((ala) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((dka) obj).invalidate();
                return;
        }
    }

    public q34(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
