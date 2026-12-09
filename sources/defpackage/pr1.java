package defpackage;
public final class pr1 extends u11 {
    public final byte d;
    public final int e;
    public final vd2 f;
    public final kw1 g;

    public pr1(kw1 kw1Var, int i, vd2 vd2Var, byte b) {
        this.d = b;
        this.g = kw1Var;
        this.e = i;
        this.f = vd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.g3(new be(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        vd2 vd2Var = this.f;
        int i = this.e;
        kw1 kw1Var = this.g;
        switch (b) {
            case 0:
                kw1Var.uc = i;
                kw1Var.vc = 6;
                vd2Var.invalidate();
                return;
            case 1:
                kw1Var.uc = i;
                kw1Var.vc = 5;
                kw1Var.xc = null;
                vd2Var.invalidate();
                return;
            default:
                kw1Var.uc = i;
                kw1Var.vc = 7;
                vd2Var.invalidate();
                return;
        }
    }
}
