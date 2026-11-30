package defpackage;

import android.animation.TypeEvaluator;
public final class tn implements TypeEvaluator {
    public v48[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        v48[] v48VarArr = (v48[]) obj;
        v48[] v48VarArr2 = (v48[]) obj2;
        if (zze.a(v48VarArr, v48VarArr2)) {
            if (!zze.a(this.a, v48VarArr)) {
                this.a = zze.e(v48VarArr);
            }
            int i = 0;
            while (true) {
                int length = v48VarArr.length;
                v48[] v48VarArr3 = this.a;
                if (i < length) {
                    v48 v48Var = v48VarArr3[i];
                    v48 v48Var2 = v48VarArr[i];
                    v48 v48Var3 = v48VarArr2[i];
                    v48Var.getClass();
                    v48Var.a = v48Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = v48Var2.b;
                        if (i2 < fArr.length) {
                            v48Var.b[i2] = (v48Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return v48VarArr3;
                }
            }
        } else {
            wd6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
