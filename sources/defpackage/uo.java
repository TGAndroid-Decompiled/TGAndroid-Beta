package defpackage;

import android.animation.TypeEvaluator;
public final class uo implements TypeEvaluator {
    public yb8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        yb8[] yb8VarArr = (yb8[]) obj;
        yb8[] yb8VarArr2 = (yb8[]) obj2;
        if (caf.a(yb8VarArr, yb8VarArr2)) {
            if (!caf.a(this.a, yb8VarArr)) {
                this.a = caf.e(yb8VarArr);
            }
            int i = 0;
            while (true) {
                int length = yb8VarArr.length;
                yb8[] yb8VarArr3 = this.a;
                if (i < length) {
                    yb8 yb8Var = yb8VarArr3[i];
                    yb8 yb8Var2 = yb8VarArr[i];
                    yb8 yb8Var3 = yb8VarArr2[i];
                    yb8Var.getClass();
                    yb8Var.a = yb8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = yb8Var2.b;
                        if (i2 < fArr.length) {
                            yb8Var.b[i2] = (yb8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return yb8VarArr3;
                }
            }
        } else {
            vi6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
