package defpackage;
public final class dt1 extends l31 {
    public final byte d;
    public final int e;
    public final eg2 f;
    public final yx1 g;

    public dt1(yx1 yx1Var, int i, eg2 eg2Var, byte b) {
        this.d = b;
        this.g = yx1Var;
        this.e = i;
        this.f = eg2Var;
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
        eg2 eg2Var = this.f;
        int i = this.e;
        yx1 yx1Var = this.g;
        switch (b) {
            case 0:
                yx1Var.Fc = i;
                yx1Var.Gc = 6;
                eg2Var.invalidate();
                return;
            case 1:
                yx1Var.Fc = i;
                yx1Var.Gc = 5;
                yx1Var.Ic = null;
                eg2Var.invalidate();
                return;
            default:
                yx1Var.Fc = i;
                yx1Var.Gc = 7;
                eg2Var.invalidate();
                return;
        }
    }
}
