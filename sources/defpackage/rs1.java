package defpackage;

import android.content.Context;
public final class rs1 extends hw1 {
    public final bw1 N;

    public rs1(bw1 bw1Var, Context context, stb stbVar, lr1 lr1Var, im0 im0Var) {
        super(context, stbVar, lr1Var, im0Var);
        this.N = bw1Var;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        super.setVisibility(i);
        qrf qrfVar = this.N.Bd;
        boolean z2 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (getMeasuredWidth() > 0) {
            z2 = true;
        }
        qrfVar.s(3, z, z2);
    }
}
