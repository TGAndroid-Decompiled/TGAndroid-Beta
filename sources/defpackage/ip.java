package defpackage;

import android.animation.TypeEvaluator;
public final class ip implements TypeEvaluator {
    public l78[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        l78[] l78VarArr = (l78[]) obj;
        l78[] l78VarArr2 = (l78[]) obj2;
        if (f6i.a(l78VarArr, l78VarArr2)) {
            if (!f6i.a(this.a, l78VarArr)) {
                this.a = f6i.e(l78VarArr);
            }
            int i = 0;
            while (true) {
                int length = l78VarArr.length;
                l78[] l78VarArr3 = this.a;
                if (i < length) {
                    l78 l78Var = l78VarArr3[i];
                    l78 l78Var2 = l78VarArr[i];
                    l78 l78Var3 = l78VarArr2[i];
                    l78Var.getClass();
                    l78Var.a = l78Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = l78Var2.b;
                        if (i2 < fArr.length) {
                            l78Var.b[i2] = (l78Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return l78VarArr3;
                }
            }
        } else {
            qf6.j("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
