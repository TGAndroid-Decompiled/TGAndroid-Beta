package defpackage;

import android.content.Context;
public final class n24 extends lkb {
    public final boolean L3;
    public final o24 M3;

    public n24(o24 o24Var, Context context, int i, f6c f6cVar, boolean z) {
        super(i, f6cVar, context);
        this.M3 = o24Var;
        this.L3 = z;
    }

    @Override
    public final ikb[] L1(ikb[] ikbVarArr) {
        if (ikbVarArr != null && this.L3) {
            int i = 0;
            while (true) {
                if (i < ikbVarArr.length) {
                    ikb ikbVar = ikbVarArr[i];
                    if (ikbVar != null && ikbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = ikbVarArr.length;
                ikb[] ikbVarArr2 = new ikb[length];
                ikbVarArr2[0] = ikbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    ikbVarArr2[i2] = ikbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return ikbVarArr2;
            }
        }
        return ikbVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.M3.d(false);
    }
}
