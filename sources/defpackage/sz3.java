package defpackage;

import android.content.Context;
public final class sz3 extends qcb {
    public final boolean I3;
    public final tz3 J3;

    public sz3(tz3 tz3Var, Context context, int i, yxb yxbVar, boolean z) {
        super(i, yxbVar, context);
        this.J3 = tz3Var;
        this.I3 = z;
    }

    @Override
    public final ncb[] L1(ncb[] ncbVarArr) {
        if (ncbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < ncbVarArr.length) {
                    ncb ncbVar = ncbVarArr[i];
                    if (ncbVar != null && ncbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = ncbVarArr.length;
                ncb[] ncbVarArr2 = new ncb[length];
                ncbVarArr2[0] = ncbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    ncbVarArr2[i2] = ncbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return ncbVarArr2;
            }
        }
        return ncbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
