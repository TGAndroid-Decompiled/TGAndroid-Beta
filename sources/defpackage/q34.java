package defpackage;

import android.content.Context;
public final class q34 extends bmb {
    public final boolean K3;
    public final r34 L3;

    public q34(r34 r34Var, Context context, int i, krd krdVar, boolean z) {
        super(i, krdVar, context);
        this.L3 = r34Var;
        this.K3 = z;
    }

    @Override
    public final ylb[] N1(ylb[] ylbVarArr) {
        if (ylbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < ylbVarArr.length) {
                    ylb ylbVar = ylbVarArr[i];
                    if (ylbVar != null && ylbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = ylbVarArr.length;
                ylb[] ylbVarArr2 = new ylb[length];
                ylbVarArr2[0] = ylbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    ylbVarArr2[i2] = ylbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return ylbVarArr2;
            }
        }
        return ylbVarArr;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
