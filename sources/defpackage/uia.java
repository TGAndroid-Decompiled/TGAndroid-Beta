package defpackage;
public final class uia implements Runnable {
    public final byte a;
    public final zja b;

    public uia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.r2 = true;
                jt4 jt4Var = zjaVar.p2;
                jt4Var.r.setText("");
                ol.F3(jt4Var.r);
                return;
            default:
                rk6 rk6Var = new rk6((byte) 24);
                if (zjaVar.d) {
                    jt4 jt4Var2 = zjaVar.p2;
                    if (jt4Var2 != null) {
                        ol.u1(jt4Var2.r);
                    }
                    ol.e3(rk6Var, 300L);
                    return;
                }
                rk6Var.run();
                return;
        }
    }
}
