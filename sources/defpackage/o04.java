package defpackage;

import android.content.Context;
public final class o04 extends mcb {
    public final boolean K3;
    public final p04 L3;

    public o04(p04 p04Var, Context context, int i, ule uleVar, boolean z) {
        super(i, uleVar, context);
        this.L3 = p04Var;
        this.K3 = z;
    }

    @Override
    public final jcb[] N1(jcb[] jcbVarArr) {
        if (jcbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < jcbVarArr.length) {
                    jcb jcbVar = jcbVarArr[i];
                    if (jcbVar != null && jcbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = jcbVarArr.length;
                jcb[] jcbVarArr2 = new jcb[length];
                jcbVarArr2[0] = jcbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    jcbVarArr2[i2] = jcbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return jcbVarArr2;
            }
        }
        return jcbVarArr;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
