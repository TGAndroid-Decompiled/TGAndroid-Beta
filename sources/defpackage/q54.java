package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class q54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public q54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                s54 s54Var = (s54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = s54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = bm.U1(f2, f, floatValue);
                }
                s54Var.a();
                return;
            case 1:
                g05 g05Var = (g05) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i);
                int i3 = iArr[0];
                if (round != i3) {
                    g05Var.p1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    return;
                }
                return;
            case 2:
                o46 o46Var = (o46) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o46Var.k1.a = vo2.f(floatValue2, ((Integer) obj).intValue(), i);
                k46 k46Var = o46Var.C0;
                if (k46Var != null) {
                    k46Var.invalidate();
                    return;
                }
                return;
            case 3:
                y48 y48Var = (y48) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y48Var.a1.a = vo2.f(floatValue3, ((Integer) obj).intValue(), i);
                t48 t48Var = y48Var.t0;
                if (t48Var != null) {
                    t48Var.invalidate();
                    return;
                }
                return;
            default:
                ((lpa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((ooa) obj).invalidate();
                return;
        }
    }

    public q54(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
