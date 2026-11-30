package defpackage;

import android.content.Context;
public final class ax3 extends i5b {
    public final boolean H3;
    public final bx3 I3;

    public ax3(bx3 bx3Var, Context context, int i, kqb kqbVar, boolean z) {
        super(i, kqbVar, context);
        this.I3 = bx3Var;
        this.H3 = z;
    }

    @Override
    public final f5b[] H1(f5b[] f5bVarArr) {
        if (f5bVarArr != null && this.H3) {
            int i = 0;
            while (true) {
                if (i < f5bVarArr.length) {
                    f5b f5bVar = f5bVarArr[i];
                    if (f5bVar != null && f5bVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = f5bVarArr.length;
                f5b[] f5bVarArr2 = new f5b[length];
                f5bVarArr2[0] = f5bVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    f5bVarArr2[i2] = f5bVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return f5bVarArr2;
            }
        }
        return f5bVarArr;
    }

    @Override
    public final void K1(int i) {
        super.K1(i);
        this.I3.d(false);
    }
}
