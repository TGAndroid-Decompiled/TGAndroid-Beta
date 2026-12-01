package defpackage;

import android.content.Context;
public final class ay3 extends u7b {
    public final boolean H3;
    public final by3 I3;

    public ay3(by3 by3Var, Context context, int i, atb atbVar, boolean z) {
        super(i, atbVar, context);
        this.I3 = by3Var;
        this.H3 = z;
    }

    @Override
    public final r7b[] K1(r7b[] r7bVarArr) {
        if (r7bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < r7bVarArr.length) {
                    r7b r7bVar = r7bVarArr[i];
                    if (r7bVar != null && r7bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = r7bVarArr.length;
                r7b[] r7bVarArr2 = new r7b[length];
                r7bVarArr2[0] = r7bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    r7bVarArr2[i2] = r7bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return r7bVarArr2;
            }
        }
        return r7bVarArr;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
