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
                b15 b15Var = (b15) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    b15Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                m56 m56Var = (m56) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m56Var.l1.a = hp2.f(floatValue2, ((Integer) obj).intValue(), i);
                i56 i56Var = m56Var.D0;
                if (i56Var != null) {
                    i56Var.invalidate();
                    return;
                }
                return;
            case 3:
                u58 u58Var = (u58) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u58Var.b1.a = hp2.f(floatValue3, ((Integer) obj).intValue(), i);
                q58 q58Var = u58Var.u0;
                if (q58Var != null) {
                    q58Var.invalidate();
                    return;
                }
                return;
            default:
                ((tqa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((wpa) obj).invalidate();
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
