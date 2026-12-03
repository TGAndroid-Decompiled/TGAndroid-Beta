package defpackage;

import android.content.Context;
public final class uy3 extends m8b {
    public final boolean H3;
    public final vy3 I3;

    public uy3(vy3 vy3Var, Context context, int i, rtb rtbVar, boolean z) {
        super(i, rtbVar, context);
        this.I3 = vy3Var;
        this.H3 = z;
    }

    @Override
    public final j8b[] L1(j8b[] j8bVarArr) {
        if (j8bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < j8bVarArr.length) {
                    j8b j8bVar = j8bVarArr[i];
                    if (j8bVar != null && j8bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = j8bVarArr.length;
                j8b[] j8bVarArr2 = new j8b[length];
                j8bVarArr2[0] = j8bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    j8bVarArr2[i2] = j8bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return j8bVarArr2;
            }
        }
        return j8bVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
