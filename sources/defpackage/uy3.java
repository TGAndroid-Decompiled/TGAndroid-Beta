package defpackage;

import android.content.Context;
public final class uy3 extends n8b {
    public final boolean H3;
    public final vy3 I3;

    public uy3(vy3 vy3Var, Context context, int i, stb stbVar, boolean z) {
        super(i, stbVar, context);
        this.I3 = vy3Var;
        this.H3 = z;
    }

    @Override
    public final k8b[] L1(k8b[] k8bVarArr) {
        if (k8bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < k8bVarArr.length) {
                    k8b k8bVar = k8bVarArr[i];
                    if (k8bVar != null && k8bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = k8bVarArr.length;
                k8b[] k8bVarArr2 = new k8b[length];
                k8bVarArr2[0] = k8bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    k8bVarArr2[i2] = k8bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return k8bVarArr2;
            }
        }
        return k8bVarArr;
    }

    @Override
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
