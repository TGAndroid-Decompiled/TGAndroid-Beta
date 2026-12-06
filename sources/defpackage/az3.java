package defpackage;

import android.content.Context;
public final class az3 extends jab {
    public final boolean I3;
    public final bz3 J3;

    public az3(bz3 bz3Var, Context context, int i, nvb nvbVar, boolean z) {
        super(i, nvbVar, context);
        this.J3 = bz3Var;
        this.I3 = z;
    }

    @Override
    public final gab[] L1(gab[] gabVarArr) {
        if (gabVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < gabVarArr.length) {
                    gab gabVar = gabVarArr[i];
                    if (gabVar != null && gabVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = gabVarArr.length;
                gab[] gabVarArr2 = new gab[length];
                gabVarArr2[0] = gabVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    gabVarArr2[i2] = gabVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return gabVarArr2;
            }
        }
        return gabVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
