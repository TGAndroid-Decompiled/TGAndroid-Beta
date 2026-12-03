package defpackage;

import android.content.Context;
public final class f44 extends n8b {
    public final byte H3;
    public final g44 I3;

    public f44(g44 g44Var, Context context, int i, stb stbVar, int i2) {
        super(i, stbVar, context);
        this.I3 = g44Var;
        this.H3 = i2;
    }

    @Override
    public final boolean I1() {
        return hc6.e(8200);
    }

    @Override
    public final void O1(int i) {
        boolean z;
        f24 f24Var;
        x24 x24Var;
        super.O1(i);
        g44 g44Var = this.I3;
        s44 s44Var = g44Var.H;
        f44 f44Var = g44Var.r;
        boolean z2 = true;
        if (f44Var.getSelectedCategory() == null) {
            z = true;
        } else {
            z = false;
        }
        int i2 = s44.U2;
        s44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (x24Var = s44Var.J) != null) {
            if (f44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            x24Var.n(z2);
        } else if (b == 0 && (f24Var = s44Var.C0) != null) {
            if (f44Var.getSelectedCategory() != null) {
                z2 = false;
            }
            f24Var.p0 = z2;
            f24Var.invalidate();
        }
        g44Var.g(false);
    }
}
