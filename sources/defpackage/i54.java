package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class i54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public i54(eoa eoaVar, int i, hna hnaVar) {
        this.a = (byte) 3;
        this.c = eoaVar;
        this.b = i;
        this.d = hnaVar;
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
                k54 k54Var = (k54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = k54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = pl.T1(f2, f, floatValue);
                }
                k54Var.a();
                return;
            case 1:
                d36 d36Var = (d36) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d36Var.E1.a = mo2.f(floatValue2, ((Integer) obj).intValue(), i);
                z26 z26Var = d36Var.W0;
                if (z26Var != null) {
                    z26Var.invalidate();
                    return;
                }
                return;
            case 2:
                j38 j38Var = (j38) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j38Var.u1.a = mo2.f(floatValue3, ((Integer) obj).intValue(), i);
                f38 f38Var = j38Var.N0;
                if (f38Var != null) {
                    f38Var.invalidate();
                    return;
                }
                return;
            default:
                ((eoa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((hna) obj).invalidate();
                return;
        }
    }

    public i54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
