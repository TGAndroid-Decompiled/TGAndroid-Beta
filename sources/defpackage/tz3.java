package defpackage;

import android.content.Context;
public final class tz3 extends neb {
    public final boolean H3;
    public final uz3 I3;

    public tz3(uz3 uz3Var, Context context, int i, k0c k0cVar, boolean z) {
        super(i, k0cVar, context);
        this.I3 = uz3Var;
        this.H3 = z;
    }

    @Override
    public final keb[] M1(keb[] kebVarArr) {
        if (kebVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < kebVarArr.length) {
                    keb kebVar = kebVarArr[i];
                    if (kebVar != null && kebVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = kebVarArr.length;
                keb[] kebVarArr2 = new keb[length];
                kebVarArr2[0] = kebVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    kebVarArr2[i2] = kebVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return kebVarArr2;
            }
        }
        return kebVarArr;
    }

    @Override
    public final void P1(int i) {
        super.P1(i);
        this.I3.d(false);
    }
}
