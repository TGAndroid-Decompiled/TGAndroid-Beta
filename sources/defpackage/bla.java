package defpackage;
public final class bla implements Runnable {
    public final byte a;
    public final gma b;

    public bla(gma gmaVar, byte b) {
        this.a = b;
        this.b = gmaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gma gmaVar = this.b;
        switch (b) {
            case 0:
                gmaVar.r2 = true;
                zt4 zt4Var = gmaVar.p2;
                zt4Var.r.setText("");
                am.H3(zt4Var.r);
                return;
            default:
                km6 km6Var = new km6((byte) 25);
                if (gmaVar.d) {
                    zt4 zt4Var2 = gmaVar.p2;
                    if (zt4Var2 != null) {
                        am.w1(zt4Var2.r);
                    }
                    am.g3(km6Var, 300L);
                    return;
                }
                km6Var.run();
                return;
        }
    }
}
