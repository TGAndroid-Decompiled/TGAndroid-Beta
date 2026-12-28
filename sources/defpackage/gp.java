package defpackage;

import android.animation.TypeEvaluator;
public final class gp implements TypeEvaluator {
    public ja8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        ja8[] ja8VarArr = (ja8[]) obj;
        ja8[] ja8VarArr2 = (ja8[]) obj2;
        if (luh.a(ja8VarArr, ja8VarArr2)) {
            if (!luh.a(this.a, ja8VarArr)) {
                this.a = luh.e(ja8VarArr);
            }
            int i = 0;
            while (true) {
                int length = ja8VarArr.length;
                ja8[] ja8VarArr3 = this.a;
                if (i < length) {
                    ja8 ja8Var = ja8VarArr3[i];
                    ja8 ja8Var2 = ja8VarArr[i];
                    ja8 ja8Var3 = ja8VarArr2[i];
                    ja8Var.getClass();
                    ja8Var.a = ja8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = ja8Var2.b;
                        if (i2 < fArr.length) {
                            ja8Var.b[i2] = (ja8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return ja8VarArr3;
                }
            }
        } else {
            ji6.l("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
