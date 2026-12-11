package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class o54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public o54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                q54 q54Var = (q54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = q54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = am.U1(f2, f, floatValue);
                }
                q54Var.a();
                return;
            case 1:
                g05 g05Var = (g05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    g05Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                l46 l46Var = (l46) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l46Var.k1.a = vo2.f(floatValue2, ((Integer) obj).intValue(), i);
                h46 h46Var = l46Var.C0;
                if (h46Var != null) {
                    h46Var.invalidate();
                    return;
                }
                return;
            case 3:
                m48 m48Var = (m48) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m48Var.a1.a = vo2.f(floatValue3, ((Integer) obj).intValue(), i);
                h48 h48Var = m48Var.t0;
                if (h48Var != null) {
                    h48Var.invalidate();
                    return;
                }
                return;
            default:
                ((epa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((hoa) obj).invalidate();
                return;
        }
    }

    public o54(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
