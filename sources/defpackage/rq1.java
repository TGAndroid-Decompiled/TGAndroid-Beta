package defpackage;
public final class rq1 extends x01 {
    public final byte d;
    public final int e;
    public final yc2 f;
    public final ov1 g;

    public rq1(ov1 ov1Var, int i, yc2 yc2Var, byte b) {
        this.d = b;
        this.g = ov1Var;
        this.e = i;
        this.f = yc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    gl.e3(new yd(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    gl.e3(new yd(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    gl.e3(new yd(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        yc2 yc2Var = this.f;
        int i = this.e;
        ov1 ov1Var = this.g;
        switch (b) {
            case 0:
                ov1Var.pc = i;
                ov1Var.qc = 6;
                yc2Var.invalidate();
                return;
            case 1:
                ov1Var.pc = i;
                ov1Var.qc = 5;
                ov1Var.sc = null;
                yc2Var.invalidate();
                return;
            default:
                ov1Var.pc = i;
                ov1Var.qc = 7;
                yc2Var.invalidate();
                return;
        }
    }
}
