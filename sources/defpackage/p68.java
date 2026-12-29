package defpackage;
public final class p68 implements Runnable {
    public final byte a;
    public final wkb b;

    public p68(wkb wkbVar, byte b) {
        this.a = b;
        this.b = wkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wkb wkbVar = this.b;
        switch (b) {
            case 0:
                g78 g78Var = wkbVar.U1;
                if (g78Var != null) {
                    g78Var.E0();
                    return;
                }
                return;
            default:
                wkbVar.k2.t1.setVisibility(8);
                return;
        }
    }
}
