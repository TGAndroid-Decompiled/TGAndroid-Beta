package defpackage;

import android.content.Context;
public final class ay3 extends q7b {
    public final boolean H3;
    public final by3 I3;

    public ay3(by3 by3Var, Context context, int i, vsb vsbVar, boolean z) {
        super(i, vsbVar, context);
        this.I3 = by3Var;
        this.H3 = z;
    }

    @Override
    public final n7b[] K1(n7b[] n7bVarArr) {
        if (n7bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < n7bVarArr.length) {
                    n7b n7bVar = n7bVarArr[i];
                    if (n7bVar != null && n7bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = n7bVarArr.length;
                n7b[] n7bVarArr2 = new n7b[length];
                n7bVarArr2[0] = n7bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    n7bVarArr2[i2] = n7bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return n7bVarArr2;
            }
        }
        return n7bVarArr;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
