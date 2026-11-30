package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class n34 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public n34(uja ujaVar, int i, xia xiaVar) {
        this.a = (byte) 3;
        this.c = ujaVar;
        this.b = i;
        this.d = xiaVar;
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
                p34 p34Var = (p34) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = p34Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = gl.S1(f2, f, floatValue);
                }
                p34Var.a();
                return;
            case 1:
                yz5 yz5Var = (yz5) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz5Var.u1.a = en2.f(floatValue2, ((Integer) obj).intValue(), i);
                uz5 uz5Var = yz5Var.M0;
                if (uz5Var != null) {
                    uz5Var.invalidate();
                    return;
                }
                return;
            case 2:
                az7 az7Var = (az7) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az7Var.k1.a = en2.f(floatValue3, ((Integer) obj).intValue(), i);
                wy7 wy7Var = az7Var.D0;
                if (wy7Var != null) {
                    wy7Var.invalidate();
                    return;
                }
                return;
            default:
                ((uja) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((xia) obj).invalidate();
                return;
        }
    }

    public n34(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
