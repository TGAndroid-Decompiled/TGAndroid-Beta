package defpackage;
public final class rma implements Runnable {
    public final byte a;
    public final wna b;

    public rma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                wnaVar.r2 = true;
                pu4 pu4Var = wnaVar.p2;
                pu4Var.r.setText("");
                bm.H3(pu4Var.r);
                return;
            default:
                nn6 nn6Var = new nn6((byte) 24);
                if (wnaVar.d) {
                    pu4 pu4Var2 = wnaVar.p2;
                    if (pu4Var2 != null) {
                        bm.w1(pu4Var2.r);
                    }
                    bm.g3(nn6Var, 300L);
                    return;
                }
                nn6Var.run();
                return;
        }
    }
}
