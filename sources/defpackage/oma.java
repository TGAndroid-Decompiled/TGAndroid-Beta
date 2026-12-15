package defpackage;
public final class oma implements Runnable {
    public final byte a;
    public final tna b;

    public oma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                tnaVar.r2 = true;
                ou4 ou4Var = tnaVar.p2;
                ou4Var.r.setText("");
                bm.H3(ou4Var.r);
                return;
            default:
                kn6 kn6Var = new kn6((byte) 24);
                if (tnaVar.d) {
                    ou4 ou4Var2 = tnaVar.p2;
                    if (ou4Var2 != null) {
                        bm.w1(ou4Var2.r);
                    }
                    bm.g3(kn6Var, 300L);
                    return;
                }
                kn6Var.run();
                return;
        }
    }
}
