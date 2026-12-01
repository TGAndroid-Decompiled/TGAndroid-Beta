package defpackage;

import android.animation.TypeEvaluator;
public final class sn implements TypeEvaluator {
    public w58[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        w58[] w58VarArr = (w58[]) obj;
        w58[] w58VarArr2 = (w58[]) obj2;
        if (c1f.a(w58VarArr, w58VarArr2)) {
            if (!c1f.a(this.a, w58VarArr)) {
                this.a = c1f.e(w58VarArr);
            }
            int i = 0;
            while (true) {
                int length = w58VarArr.length;
                w58[] w58VarArr3 = this.a;
                if (i < length) {
                    w58 w58Var = w58VarArr3[i];
                    w58 w58Var2 = w58VarArr[i];
                    w58 w58Var3 = w58VarArr2[i];
                    w58Var.getClass();
                    w58Var.a = w58Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = w58Var2.b;
                        if (i2 < fArr.length) {
                            w58Var.b[i2] = (w58Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return w58VarArr3;
                }
            }
        } else {
            te6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
