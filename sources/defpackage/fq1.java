package defpackage;
public final class fq1 extends m01 {
    public final byte d;
    public final int e;
    public final ec2 f;
    public final cv1 g;

    public fq1(cv1 cv1Var, int i, ec2 ec2Var, byte b) {
        this.d = b;
        this.g = cv1Var;
        this.e = i;
        this.f = ec2Var;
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
        ec2 ec2Var = this.f;
        int i = this.e;
        cv1 cv1Var = this.g;
        switch (b) {
            case 0:
                cv1Var.mc = i;
                cv1Var.nc = 6;
                ec2Var.invalidate();
                return;
            case 1:
                cv1Var.mc = i;
                cv1Var.nc = 5;
                cv1Var.pc = null;
                ec2Var.invalidate();
                return;
            default:
                cv1Var.mc = i;
                cv1Var.nc = 7;
                ec2Var.invalidate();
                return;
        }
    }
}
