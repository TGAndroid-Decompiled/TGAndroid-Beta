package defpackage;

import android.animation.TypeEvaluator;
public final class uo implements TypeEvaluator {
    public y38[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        y38[] y38VarArr = (y38[]) obj;
        y38[] y38VarArr2 = (y38[]) obj2;
        if (rye.a(y38VarArr, y38VarArr2)) {
            if (!rye.a(this.a, y38VarArr)) {
                this.a = rye.e(y38VarArr);
            }
            int i = 0;
            while (true) {
                int length = y38VarArr.length;
                y38[] y38VarArr3 = this.a;
                if (i < length) {
                    y38 y38Var = y38VarArr3[i];
                    y38 y38Var2 = y38VarArr[i];
                    y38 y38Var3 = y38VarArr2[i];
                    y38Var.getClass();
                    y38Var.a = y38Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = y38Var2.b;
                        if (i2 < fArr.length) {
                            y38Var.b[i2] = (y38Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return y38VarArr3;
                }
            }
        } else {
            no5.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
