package defpackage;

import android.content.Context;
public final class tz3 extends rcb {
    public final boolean I3;
    public final uz3 J3;

    public tz3(uz3 uz3Var, Context context, int i, ayb aybVar, boolean z) {
        super(i, aybVar, context);
        this.J3 = uz3Var;
        this.I3 = z;
    }

    @Override
    public final ocb[] L1(ocb[] ocbVarArr) {
        if (ocbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < ocbVarArr.length) {
                    ocb ocbVar = ocbVarArr[i];
                    if (ocbVar != null && ocbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = ocbVarArr.length;
                ocb[] ocbVarArr2 = new ocb[length];
                ocbVarArr2[0] = ocbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    ocbVarArr2[i2] = ocbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return ocbVarArr2;
            }
        }
        return ocbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
