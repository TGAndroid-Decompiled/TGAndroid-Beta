package defpackage;

import android.animation.TypeEvaluator;
public final class gp implements TypeEvaluator {
    public bc8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        bc8[] bc8VarArr = (bc8[]) obj;
        bc8[] bc8VarArr2 = (bc8[]) obj2;
        if (dyh.a(bc8VarArr, bc8VarArr2)) {
            if (!dyh.a(this.a, bc8VarArr)) {
                this.a = dyh.e(bc8VarArr);
            }
            int i = 0;
            while (true) {
                int length = bc8VarArr.length;
                bc8[] bc8VarArr3 = this.a;
                if (i < length) {
                    bc8 bc8Var = bc8VarArr3[i];
                    bc8 bc8Var2 = bc8VarArr[i];
                    bc8 bc8Var3 = bc8VarArr2[i];
                    bc8Var.getClass();
                    bc8Var.a = bc8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = bc8Var2.b;
                        if (i2 < fArr.length) {
                            bc8Var.b[i2] = (bc8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return bc8VarArr3;
                }
            }
        } else {
            ej6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
