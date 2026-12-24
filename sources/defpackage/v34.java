package defpackage;

import android.content.Context;
public final class v34 extends imb {
    public final boolean K3;
    public final w34 L3;

    public v34(w34 w34Var, Context context, int i, h8c h8cVar, boolean z) {
        super(i, h8cVar, context);
        this.L3 = w34Var;
        this.K3 = z;
    }

    @Override
    public final fmb[] M1(fmb[] fmbVarArr) {
        if (fmbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < fmbVarArr.length) {
                    fmb fmbVar = fmbVarArr[i];
                    if (fmbVar != null && fmbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = fmbVarArr.length;
                fmb[] fmbVarArr2 = new fmb[length];
                fmbVarArr2[0] = fmbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    fmbVarArr2[i2] = fmbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return fmbVarArr2;
            }
        }
        return fmbVarArr;
    }

    @Override
    public final void P1(int i) {
        super.P1(i);
        this.L3.d(false);
    }
}
