package defpackage;

import android.content.Context;
public final class ez3 extends ebb {
    public final boolean I3;
    public final fz3 J3;

    public ez3(fz3 fz3Var, Context context, int i, iwb iwbVar, boolean z) {
        super(i, iwbVar, context);
        this.J3 = fz3Var;
        this.I3 = z;
    }

    @Override
    public final bbb[] L1(bbb[] bbbVarArr) {
        if (bbbVarArr != null && this.I3) {
            int i = 0;
            while (true) {
                if (i < bbbVarArr.length) {
                    bbb bbbVar = bbbVarArr[i];
                    if (bbbVar != null && bbbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = bbbVarArr.length;
                bbb[] bbbVarArr2 = new bbb[length];
                bbbVarArr2[0] = bbbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    bbbVarArr2[i2] = bbbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return bbbVarArr2;
            }
        }
        return bbbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.J3.d(false);
    }
}
