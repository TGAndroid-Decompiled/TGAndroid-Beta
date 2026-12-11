package defpackage;

import android.content.Context;
public final class cz3 extends abb {
    public final boolean I3;
    public final dz3 J3;

    public cz3(dz3 dz3Var, Context context, int i, ewb ewbVar, boolean z) {
        super(i, ewbVar, context);
        this.J3 = dz3Var;
        this.I3 = z;
    }

    @Override
    public final xab[] L1(xab[] xabVarArr) {
        if (xabVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < xabVarArr.length) {
                    xab xabVar = xabVarArr[i];
                    if (xabVar != null && xabVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = xabVarArr.length;
                xab[] xabVarArr2 = new xab[length];
                xabVarArr2[0] = xabVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    xabVarArr2[i2] = xabVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return xabVarArr2;
            }
        }
        return xabVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
