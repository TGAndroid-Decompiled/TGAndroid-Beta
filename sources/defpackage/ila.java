package defpackage;
public final class ila implements Runnable {
    public final byte a;
    public final nma b;

    public ila(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.r2 = true;
                bu4 bu4Var = nmaVar.p2;
                bu4Var.r.setText("");
                bm.H3(bu4Var.r);
                return;
            default:
                lm6 lm6Var = new lm6((byte) 25);
                if (nmaVar.d) {
                    bu4 bu4Var2 = nmaVar.p2;
                    if (bu4Var2 != null) {
                        bm.w1(bu4Var2.r);
                    }
                    bm.g3(lm6Var, 300L);
                    return;
                }
                lm6Var.run();
                return;
        }
    }
}
