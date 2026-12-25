package defpackage;

import android.animation.TypeEvaluator;
public final class vp implements TypeEvaluator {
    public mh8[] a;

    @Override
    public final Object evaluate(float f, Object obj, Object obj2) {
        mh8[] mh8VarArr = (mh8[]) obj;
        mh8[] mh8VarArr2 = (mh8[]) obj2;
        if (xif.a(mh8VarArr, mh8VarArr2)) {
            if (!xif.a(this.a, mh8VarArr)) {
                this.a = xif.e(mh8VarArr);
            }
            int i = 0;
            while (true) {
                int length = mh8VarArr.length;
                mh8[] mh8VarArr3 = this.a;
                if (i < length) {
                    mh8 mh8Var = mh8VarArr3[i];
                    mh8 mh8Var2 = mh8VarArr[i];
                    mh8 mh8Var3 = mh8VarArr2[i];
                    mh8Var.getClass();
                    mh8Var.a = mh8Var2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = mh8Var2.b;
                        if (i2 < fArr.length) {
                            mh8Var.b[i2] = (mh8Var3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                            i2++;
                        }
                    }
                    i++;
                } else {
                    return mh8VarArr3;
                }
            }
        } else {
            to6.k("Can't interpolate between two incompatible pathData");
            return null;
        }
    }
}
