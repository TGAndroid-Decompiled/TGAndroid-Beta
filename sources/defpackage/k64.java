package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class k64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public k64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                m64 m64Var = (m64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = m64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = nm.V1(f2, f, floatValue);
                }
                m64Var.a();
                return;
            case 1:
                c25 c25Var = (c25) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    c25Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                u56 u56Var = (u56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u56Var.p1.a = so2.f(floatValue2, ((Integer) obj).intValue(), i);
                q56 q56Var = u56Var.G0;
                if (q56Var != null) {
                    q56Var.invalidate();
                    return;
                }
                return;
            case 3:
                q78 q78Var = (q78) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q78Var.g1.a = so2.f(floatValue3, ((Integer) obj).intValue(), i);
                z68 z68Var = q78Var.x0;
                if (z68Var != null) {
                    z68Var.invalidate();
                    return;
                }
                return;
            default:
                ((wqa) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((kqa) obj).invalidate();
                return;
        }
    }

    public k64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
