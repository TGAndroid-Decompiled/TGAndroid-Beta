package defpackage;

import android.animation.TypeEvaluator;
public final class go implements TypeEvaluator {
    public p68[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        p68[] p68VarArr = (p68[]) obj;
        p68[] p68VarArr2 = (p68[]) obj2;
        if (d2f.a(p68VarArr, p68VarArr2)) {
            if (!d2f.a(this.a, p68VarArr)) {
                this.a = d2f.e(p68VarArr);
            }
            int i = 0;
            while (true) {
                int length = p68VarArr.length;
                p68[] p68VarArr3 = this.a;
                if (i < length) {
                    p68 p68Var = p68VarArr3[i];
                    p68 p68Var2 = p68VarArr[i];
                    p68 p68Var3 = p68VarArr2[i];
                    p68Var.getClass();
                    p68Var.a = p68Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = p68Var2.b;
                        if (i2 < fArr.length) {
                            p68Var.b[i2] = (p68Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return p68VarArr3;
                }
            }
        } else {
            nf6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
