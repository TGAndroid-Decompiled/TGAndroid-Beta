package defpackage;
public final class poa implements Runnable {
    public final byte a;
    public final tpa b;

    public poa(tpa tpaVar, byte b) {
        this.a = b;
        this.b = tpaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tpa tpaVar = this.b;
        switch (b) {
            case 0:
                tpaVar.r2 = true;
                ou4 ou4Var = tpaVar.p2;
                ou4Var.r.setText("");
                bm.I3(ou4Var.r);
                return;
            default:
                ft6 ft6Var = new ft6((byte) 23);
                if (tpaVar.d) {
                    ou4 ou4Var2 = tpaVar.p2;
                    if (ou4Var2 != null) {
                        bm.x1(ou4Var2.r);
                    }
                    bm.h3(ft6Var, 300L);
                    return;
                }
                ft6Var.run();
                return;
        }
    }
}
