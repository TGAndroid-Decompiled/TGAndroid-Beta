package defpackage;

import android.animation.TypeEvaluator;
public final class mo implements TypeEvaluator {
    public g88[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        g88[] g88VarArr = (g88[]) obj;
        g88[] g88VarArr2 = (g88[]) obj2;
        if (c4f.a(g88VarArr, g88VarArr2)) {
            if (!c4f.a(this.a, g88VarArr)) {
                this.a = c4f.e(g88VarArr);
            }
            int i = 0;
            while (true) {
                int length = g88VarArr.length;
                g88[] g88VarArr3 = this.a;
                if (i < length) {
                    g88 g88Var = g88VarArr3[i];
                    g88 g88Var2 = g88VarArr[i];
                    g88 g88Var3 = g88VarArr2[i];
                    g88Var.getClass();
                    g88Var.a = g88Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = g88Var2.b;
                        if (i2 < fArr.length) {
                            g88Var.b[i2] = (g88Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return g88VarArr3;
                }
            }
        } else {
            eg6.i("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
