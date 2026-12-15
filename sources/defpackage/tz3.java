package defpackage;

import android.content.Context;
public final class tz3 extends tcb {
    public final boolean I3;
    public final uz3 J3;

    public tz3(uz3 uz3Var, Context context, int i, cyb cybVar, boolean z) {
        super(i, cybVar, context);
        this.J3 = uz3Var;
        this.I3 = z;
    }

    @Override
    public final qcb[] L1(qcb[] qcbVarArr) {
        if (qcbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < qcbVarArr.length) {
                    qcb qcbVar = qcbVarArr[i];
                    if (qcbVar != null && qcbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = qcbVarArr.length;
                qcb[] qcbVarArr2 = new qcb[length];
                qcbVarArr2[0] = qcbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    qcbVarArr2[i2] = qcbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return qcbVarArr2;
            }
        }
        return qcbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
