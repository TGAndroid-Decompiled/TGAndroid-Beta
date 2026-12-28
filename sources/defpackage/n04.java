package defpackage;

import android.content.Context;
public final class n04 extends tab {
    public final boolean K3;
    public final o04 L3;

    public n04(o04 o04Var, Context context, int i, wie wieVar, boolean z) {
        super(i, wieVar, context);
        this.L3 = o04Var;
        this.K3 = z;
    }

    @Override
    public final qab[] N1(qab[] qabVarArr) {
        if (qabVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < qabVarArr.length) {
                    qab qabVar = qabVarArr[i];
                    if (qabVar != null && qabVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = qabVarArr.length;
                qab[] qabVarArr2 = new qab[length];
                qabVarArr2[0] = qabVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    qabVarArr2[i2] = qabVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return qabVarArr2;
            }
        }
        return qabVarArr;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
