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
                kt4 kt4Var = zjaVar.p2;
                kt4Var.r.setText("");
                pl.G3(kt4Var.r);
                return;
            default:
                sk6 sk6Var = new sk6((byte) 24);
                if (zjaVar.d) {
                    kt4 kt4Var2 = zjaVar.p2;
                    if (kt4Var2 != null) {
                        pl.v1(kt4Var2.r);
                    }
                    pl.f3(sk6Var, 300L);
                    return;
                }
                sk6Var.run();
                return;
        }
    }
}
