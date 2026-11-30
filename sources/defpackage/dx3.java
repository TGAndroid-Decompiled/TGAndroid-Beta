package defpackage;

import android.content.Context;
public final class dx3 extends o6b {
    public final boolean H3;
    public final ex3 I3;

    public dx3(ex3 ex3Var, Context context, int i, trb trbVar, boolean z) {
        super(i, trbVar, context);
        this.I3 = ex3Var;
        this.H3 = z;
    }

    @Override
    public final l6b[] H1(l6b[] l6bVarArr) {
        if (l6bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < l6bVarArr.length) {
                    l6b l6bVar = l6bVarArr[i];
                    if (l6bVar != null && l6bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = l6bVarArr.length;
                l6b[] l6bVarArr2 = new l6b[length];
                l6bVarArr2[0] = l6bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    l6bVarArr2[i2] = l6bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return l6bVarArr2;
            }
        }
        return l6bVarArr;
    }

    @Override
    public final void K1(int i) {
        super.K1(i);
        this.I3.d(false);
    }
}
