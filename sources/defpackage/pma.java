package defpackage;
public final class pma implements Runnable {
    public final byte a;
    public final una b;

    public pma(una unaVar, byte b) {
        this.a = b;
        this.b = unaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        una unaVar = this.b;
        switch (b) {
            case 0:
                unaVar.r2 = true;
                pu4 pu4Var = unaVar.p2;
                pu4Var.r.setText("");
                bm.H3(pu4Var.r);
                return;
            default:
                ln6 ln6Var = new ln6((byte) 24);
                if (unaVar.d) {
                    pu4 pu4Var2 = unaVar.p2;
                    if (pu4Var2 != null) {
                        bm.w1(pu4Var2.r);
                    }
                    bm.g3(ln6Var, 300L);
                    return;
                }
                ln6Var.run();
                return;
        }
    }
}
