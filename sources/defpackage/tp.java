package defpackage;

import android.animation.TypeEvaluator;
public final class tp implements TypeEvaluator {
    public hi8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        hi8[] hi8VarArr = (hi8[]) obj;
        hi8[] hi8VarArr2 = (hi8[]) obj2;
        if (m3h.a(hi8VarArr, hi8VarArr2)) {
            if (!m3h.a(this.a, hi8VarArr)) {
                this.a = m3h.e(hi8VarArr);
            }
            int i = 0;
            while (true) {
                int length = hi8VarArr.length;
                hi8[] hi8VarArr3 = this.a;
                if (i < length) {
                    hi8 hi8Var = hi8VarArr3[i];
                    hi8 hi8Var2 = hi8VarArr[i];
                    hi8 hi8Var3 = hi8VarArr2[i];
                    hi8Var.getClass();
                    hi8Var.a = hi8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = hi8Var2.b;
                        if (i2 < fArr.length) {
                            hi8Var.b[i2] = (hi8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return hi8VarArr3;
                }
            }
        } else {
            po6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
