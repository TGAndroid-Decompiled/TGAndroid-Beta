package defpackage;
public final class lt1 implements Runnable {
    public final byte a;
    public final mt1 b;

    public lt1(mt1 mt1Var, byte b) {
        this.a = b;
        this.b = mt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt1 mt1Var = this.b;
        switch (b) {
            case 0:
                rs1 rs1Var = mt1Var.L.e0;
                if (rs1Var != null) {
                    rs1Var.X0 = false;
                    oz1 oz1Var = rs1Var.Y0;
                    if (oz1Var != null) {
                        oz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                rs1 rs1Var2 = mt1Var.L.e0;
                if (rs1Var2 != null) {
                    rs1Var2.u1();
                    return;
                }
                return;
        }
    }
}
