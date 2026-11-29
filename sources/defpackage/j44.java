package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class j44 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j44(bka bkaVar, int i, eja ejaVar) {
        this.a = (byte) 3;
        this.c = bkaVar;
        this.b = i;
        this.d = ejaVar;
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
                l44 l44Var = (l44) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = l44Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = hm.R1(f2, f, floatValue);
                }
                l44Var.a();
                return;
            case 1:
                t06 t06Var = (t06) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t06Var.A1.a = co2.f(floatValue2, ((Integer) obj).intValue(), i);
                p06 p06Var = t06Var.S0;
                if (p06Var != null) {
                    p06Var.invalidate();
                    return;
                }
                return;
            case 2:
                mz7 mz7Var = (mz7) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz7Var.q1.a = co2.f(floatValue3, ((Integer) obj).intValue(), i);
                iz7 iz7Var = mz7Var.J0;
                if (iz7Var != null) {
                    iz7Var.invalidate();
                    return;
                }
                return;
            default:
                ((bka) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((eja) obj).invalidate();
                return;
        }
    }

    public j44(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
