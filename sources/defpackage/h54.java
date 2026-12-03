package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class h54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public h54(uma umaVar, int i, xla xlaVar) {
        this.a = (byte) 3;
        this.c = umaVar;
        this.b = i;
        this.d = xlaVar;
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
                j54 j54Var = (j54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = j54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = ol.S1(f2, f, floatValue);
                }
                j54Var.a();
                return;
            case 1:
                s26 s26Var = (s26) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s26Var.E1.a = lo2.f(floatValue2, ((Integer) obj).intValue(), i);
                o26 o26Var = s26Var.W0;
                if (o26Var != null) {
                    o26Var.invalidate();
                    return;
                }
                return;
            case 2:
                b28 b28Var = (b28) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b28Var.u1.a = lo2.f(floatValue3, ((Integer) obj).intValue(), i);
                x18 x18Var = b28Var.N0;
                if (x18Var != null) {
                    x18Var.invalidate();
                    return;
                }
                return;
            default:
                ((uma) obj2).e.S1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((xla) obj).invalidate();
                return;
        }
    }

    public h54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
