package defpackage;

import android.animation.TypeEvaluator;
public final class ho implements TypeEvaluator {
    public z78[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        z78[] z78VarArr = (z78[]) obj;
        z78[] z78VarArr2 = (z78[]) obj2;
        if (y3f.a(z78VarArr, z78VarArr2)) {
            if (!y3f.a(this.a, z78VarArr)) {
                this.a = y3f.e(z78VarArr);
            }
            int i = 0;
            while (true) {
                int length = z78VarArr.length;
                z78[] z78VarArr3 = this.a;
                if (i < length) {
                    z78 z78Var = z78VarArr3[i];
                    z78 z78Var2 = z78VarArr[i];
                    z78 z78Var3 = z78VarArr2[i];
                    z78Var.getClass();
                    z78Var.a = z78Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = z78Var2.b;
                        if (i2 < fArr.length) {
                            z78Var.b[i2] = (z78Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return z78VarArr3;
                }
            }
        } else {
            zf6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
