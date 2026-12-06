package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;
public final class m54 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public m54(qoa qoaVar, int i, tna tnaVar) {
        this.a = (byte) 3;
        this.c = qoaVar;
        this.b = i;
        this.d = tnaVar;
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
                o54 o54Var = (o54) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i2 = 0; i2 < 3; i2++) {
                    float[] fArr2 = o54Var.f;
                    float f2 = fArr[i2];
                    if (i2 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    fArr2[i2] = ul.T1(f2, f, floatValue);
                }
                o54Var.a();
                return;
            case 1:
                i36 i36Var = (i36) obj2;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i36Var.k1.a = qo2.f(floatValue2, ((Integer) obj).intValue(), i);
                e36 e36Var = i36Var.C0;
                if (e36Var != null) {
                    e36Var.invalidate();
                    return;
                }
                return;
            case 2:
                q38 q38Var = (q38) obj2;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q38Var.a1.a = qo2.f(floatValue3, ((Integer) obj).intValue(), i);
                m38 m38Var = q38Var.t0;
                if (m38Var != null) {
                    m38Var.invalidate();
                    return;
                }
                return;
            default:
                ((qoa) obj2).e.U1.put(i, (Float) valueAnimator.getAnimatedValue());
                ((tna) obj).invalidate();
                return;
        }
    }

    public m54(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }
}
