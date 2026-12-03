package defpackage;
public final class fr1 extends k11 {
    public final byte d;
    public final int e;
    public final md2 f;
    public final cw1 g;

    public fr1(cw1 cw1Var, int i, md2 md2Var, byte b) {
        this.d = b;
        this.g = cw1Var;
        this.e = i;
        this.f = md2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pl.f3(new he(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    pl.f3(new he(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    pl.f3(new he(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        md2 md2Var = this.f;
        int i = this.e;
        cw1 cw1Var = this.g;
        switch (b) {
            case 0:
                cw1Var.pc = i;
                cw1Var.qc = 6;
                md2Var.invalidate();
                return;
            case 1:
                cw1Var.pc = i;
                cw1Var.qc = 5;
                cw1Var.sc = null;
                md2Var.invalidate();
                return;
            default:
                cw1Var.pc = i;
                cw1Var.qc = 7;
                md2Var.invalidate();
                return;
        }
    }
}
