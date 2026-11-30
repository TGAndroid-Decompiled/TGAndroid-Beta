package defpackage;
public final class dk8 implements Runnable {
    public final byte a;
    public final lk8 b;

    public dk8(lk8 lk8Var, boolean z) {
        this.a = (byte) 0;
        this.b = lk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lk8 lk8Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new dk8(lk8Var, (byte) 3));
                ec2 ec2Var = lk8Var.M;
                if (ec2Var != null) {
                    ec2Var.setVisibility(0);
                    ec2 ec2Var2 = lk8Var.M;
                    ec2Var2.d6 = null;
                    ec2Var2.invalidate();
                }
                vt1 vt1Var = lk8Var.f0;
                if (vt1Var != null) {
                    gl.d3(vt1Var);
                    lk8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                lk8Var.b(false);
                return;
            case 2:
                lk8Var.b(false);
                return;
            default:
                lk8Var.c();
                return;
        }
    }

    public dk8(lk8 lk8Var, byte b) {
        this.a = b;
        this.b = lk8Var;
    }
}
