package defpackage;
public final class iu1 extends m01 {
    public final ec2 d;
    public final mu1 e;

    public iu1(mu1 mu1Var, ec2 ec2Var) {
        this.e = mu1Var;
        this.d = ec2Var;
    }

    @Override
    public final void c(boolean z) {
        if (!z) {
            gl.e3(new bp1(this.e.a, (byte) 7), 250L);
        }
    }

    @Override
    public final void d() {
        cv1 cv1Var = this.e.a;
        ec2 ec2Var = this.d;
        cv1Var.mc = ec2Var.getMessageObject().e1();
        cv1Var.nc = 2;
        cv1Var.oc = null;
        ec2Var.invalidate();
    }
}
