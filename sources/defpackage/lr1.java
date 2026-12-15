package defpackage;
public final class lr1 extends u11 {
    public final byte d;
    public final int e;
    public final yd2 f;
    public final gw1 g;

    public lr1(gw1 gw1Var, int i, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.f = yd2Var;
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
        yd2 yd2Var = this.f;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.xc = i;
                gw1Var.yc = 6;
                yd2Var.invalidate();
                return;
            case 1:
                gw1Var.xc = i;
                gw1Var.yc = 5;
                gw1Var.Ac = null;
                yd2Var.invalidate();
                return;
            default:
                gw1Var.xc = i;
                gw1Var.yc = 7;
                yd2Var.invalidate();
                return;
        }
    }
}
