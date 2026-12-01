package defpackage;

import android.content.Context;
public final class by3 extends t7b {
    public final boolean H3;
    public final cy3 I3;

    public by3(cy3 cy3Var, Context context, int i, ysb ysbVar, boolean z) {
        super(i, ysbVar, context);
        this.I3 = cy3Var;
        this.H3 = z;
    }

    @Override
    public final q7b[] K1(q7b[] q7bVarArr) {
        if (q7bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < q7bVarArr.length) {
                    q7b q7bVar = q7bVarArr[i];
                    if (q7bVar != null && q7bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = q7bVarArr.length;
                q7b[] q7bVarArr2 = new q7b[length];
                q7bVarArr2[0] = q7bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    q7bVarArr2[i2] = q7bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return q7bVarArr2;
            }
        }
        return q7bVarArr;
    }

    @Override
    public final void N1(int i) {
        super.N1(i);
        this.I3.d(false);
    }
}
