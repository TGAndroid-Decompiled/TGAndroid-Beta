package defpackage;
public final class pua implements Runnable {
    public final byte a;
    public final tva b;

    public pua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                tvaVar.u2 = true;
                ky4 ky4Var = tvaVar.s2;
                ky4Var.r.setText("");
                cm.H3(ky4Var.r);
                return;
            default:
                us6 us6Var = new us6((byte) 24);
                if (tvaVar.d) {
                    ky4 ky4Var2 = tvaVar.s2;
                    if (ky4Var2 != null) {
                        cm.w1(ky4Var2.r);
                    }
                    cm.g3(us6Var, 300L);
                    return;
                }
                us6Var.run();
                return;
        }
    }
}
