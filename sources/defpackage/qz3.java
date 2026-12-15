package defpackage;

import android.content.Context;
public final class qz3 extends ncb {
    public final boolean I3;
    public final rz3 J3;

    public qz3(rz3 rz3Var, Context context, int i, rxb rxbVar, boolean z) {
        super(i, rxbVar, context);
        this.J3 = rz3Var;
        this.I3 = z;
    }

    @Override
    public final kcb[] L1(kcb[] kcbVarArr) {
        if (kcbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < kcbVarArr.length) {
                    kcb kcbVar = kcbVarArr[i];
                    if (kcbVar != null && kcbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = kcbVarArr.length;
                kcb[] kcbVarArr2 = new kcb[length];
                kcbVarArr2[0] = kcbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    kcbVarArr2[i2] = kcbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return kcbVarArr2;
            }
        }
        return kcbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
