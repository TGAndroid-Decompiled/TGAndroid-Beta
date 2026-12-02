package defpackage;
public final class er1 extends j11 {
    public final byte d;
    public final int e;
    public final ld2 f;
    public final bw1 g;

    public er1(bw1 bw1Var, int i, ld2 ld2Var, byte b) {
        this.d = b;
        this.g = bw1Var;
        this.e = i;
        this.f = ld2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ol.e3(new ge(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    ol.e3(new ge(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ol.e3(new ge(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        ld2 ld2Var = this.f;
        int i = this.e;
        bw1 bw1Var = this.g;
        switch (b) {
            case 0:
                bw1Var.pc = i;
                bw1Var.qc = 6;
                ld2Var.invalidate();
                return;
            case 1:
                bw1Var.pc = i;
                bw1Var.qc = 5;
                bw1Var.sc = null;
                ld2Var.invalidate();
                return;
            default:
                bw1Var.pc = i;
                bw1Var.qc = 7;
                ld2Var.invalidate();
                return;
        }
    }
}
