package defpackage;
public final class fwa implements Runnable {
    public final byte a;
    public final jxa b;

    public fwa(jxa jxaVar, byte b) {
        this.a = b;
        this.b = jxaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxa jxaVar = this.b;
        switch (b) {
            case 0:
                jxaVar.u2 = true;
                oz4 oz4Var = jxaVar.s2;
                oz4Var.r.setText("");
                cn.I3(oz4Var.r);
                return;
            default:
                hz6 hz6Var = new hz6((byte) 23);
                if (jxaVar.d) {
                    oz4 oz4Var2 = jxaVar.s2;
                    if (oz4Var2 != null) {
                        cn.x1(oz4Var2.r);
                    }
                    cn.h3(hz6Var, 300L);
                    return;
                }
                hz6Var.run();
                return;
        }
    }
}
