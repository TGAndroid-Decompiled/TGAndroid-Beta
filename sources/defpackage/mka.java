package defpackage;
public final class mka implements Runnable {
    public final byte a;
    public final qla b;

    public mka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                qlaVar.r2 = true;
                wt4 wt4Var = qlaVar.p2;
                wt4Var.r.setText("");
                ul.G3(wt4Var.r);
                return;
            default:
                hl6 hl6Var = new hl6((byte) 24);
                if (qlaVar.d) {
                    wt4 wt4Var2 = qlaVar.p2;
                    if (wt4Var2 != null) {
                        ul.v1(wt4Var2.r);
                    }
                    ul.f3(hl6Var, 300L);
                    return;
                }
                hl6Var.run();
                return;
        }
    }
}
