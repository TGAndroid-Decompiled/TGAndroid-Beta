package defpackage;
public final class fq1 extends m01 {
    public final byte d;
    public final int e;
    public final fc2 f;
    public final cv1 g;

    public fq1(cv1 cv1Var, int i, fc2 fc2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.f = fc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hl.e3(new zd(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    hl.e3(new zd(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    hl.e3(new zd(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        fc2 fc2Var = this.f;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.pc = i;
                cv1Var.qc = 6;
                fc2Var.invalidate();
                return;
            case 1:
                cv1Var.pc = i;
                cv1Var.qc = 5;
                cv1Var.sc = null;
                fc2Var.invalidate();
                return;
            default:
                cv1Var.pc = i;
                cv1Var.qc = 7;
                fc2Var.invalidate();
                return;
        }
    }
}
