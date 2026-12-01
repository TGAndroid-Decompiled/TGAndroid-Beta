package defpackage;
public final class rh6 implements ed {
    public final byte a;
    public final xk6 b;

    public rh6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                xk6Var.b[xk6Var.a].e();
                xk6Var.y1(true, true);
                return;
            default:
                xk6Var.m0 = true;
                if (xk6Var.a != 0) {
                    xk6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
