package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class j64 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public j64(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                l64 l64Var = (l64) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = l64Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = nm.V1(f2, f, floatValue);
                }
                l64Var.a();
                return;
            case 1:
                b25 b25Var = (b25) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    b25Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                t56 t56Var = (t56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t56Var.p1.a = ro2.f(floatValue2, ((Integer) obj).intValue(), i);
                p56 p56Var = t56Var.G0;
                if (p56Var != null) {
                    p56Var.invalidate();
                    return;
                }
                return;
            case 3:
                y58 y58Var = (y58) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y58Var.g1.a = ro2.f(floatValue3, ((Integer) obj).intValue(), i);
                h58 h58Var = y58Var.x0;
                if (h58Var != null) {
                    h58Var.invalidate();
                    return;
                }
                return;
            default:
                ((dpa) obj2).e.F1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((roa) obj).invalidate();
                return;
        }
    }

    public j64(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
