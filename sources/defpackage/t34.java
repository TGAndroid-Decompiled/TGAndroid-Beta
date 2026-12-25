package defpackage;

import android.content.Context;
public final class t34 extends jlb {
    public final boolean K3;
    public final u34 L3;

    public t34(u34 u34Var, Context context, int i, z6c z6cVar, boolean z) {
        super(i, z6cVar, context);
        this.L3 = u34Var;
        this.K3 = z;
    }

    @Override
    public final glb[] N1(glb[] glbVarArr) {
        if (glbVarArr != null && this.K3) {
            int i = 0;
            while (true) {
                if (i < glbVarArr.length) {
                    glb glbVar = glbVarArr[i];
                    if (glbVar != null && glbVar.b) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                int length = glbVarArr.length;
                glb[] glbVarArr2 = new glb[length];
                glbVarArr2[0] = glbVarArr[i];
                for (int i2 = 1; i2 < length; i2++) {
                    glbVarArr2[i2] = glbVarArr[i2 <= i ? i2 - 1 : i2];
                }
                return glbVarArr2;
            }
        }
        return glbVarArr;
    }

    @Override
    public final void Q1(int i) {
        super.Q1(i);
        this.L3.d(false);
    }
}
