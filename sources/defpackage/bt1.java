package defpackage;
public final class bt1 extends j31 {
    public final byte d;
    public final int e;
    public final dg2 f;
    public final wx1 g;

    public bt1(wx1 wx1Var, int i, dg2 dg2Var, byte b) {
        this.d = b;
        this.g = wx1Var;
        this.e = i;
        this.f = dg2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cn.h3(new cf(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    cn.h3(new cf(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cn.h3(new cf(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        dg2 dg2Var = this.f;
        int i = this.e;
        wx1 wx1Var = this.g;
        switch (b) {
            case 0:
                wx1Var.Fc = i;
                wx1Var.Gc = 6;
                dg2Var.invalidate();
                return;
            case 1:
                wx1Var.Fc = i;
                wx1Var.Gc = 5;
                wx1Var.Ic = null;
                dg2Var.invalidate();
                return;
            default:
                wx1Var.Fc = i;
                wx1Var.Gc = 7;
                dg2Var.invalidate();
                return;
        }
    }
}
