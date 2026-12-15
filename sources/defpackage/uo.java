package defpackage;

import android.animation.TypeEvaluator;
public final class uo implements TypeEvaluator {
    public ha8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        ha8[] ha8VarArr = (ha8[]) obj;
        ha8[] ha8VarArr2 = (ha8[]) obj2;
        if (x6f.a(ha8VarArr, ha8VarArr2)) {
            if (!x6f.a(this.a, ha8VarArr)) {
                this.a = x6f.e(ha8VarArr);
            }
            int i = 0;
            while (true) {
                int length = ha8VarArr.length;
                ha8[] ha8VarArr3 = this.a;
                if (i < length) {
                    ha8 ha8Var = ha8VarArr3[i];
                    ha8 ha8Var2 = ha8VarArr[i];
                    ha8 ha8Var3 = ha8VarArr2[i];
                    ha8Var.getClass();
                    ha8Var.a = ha8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = ha8Var2.b;
                        if (i2 < fArr.length) {
                            ha8Var.b[i2] = (ha8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return ha8VarArr3;
                }
            }
        } else {
            hi6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
