package defpackage;
public final class ebb implements Runnable {
    public final byte a;
    public final kbb b;

    public ebb(kbb kbbVar, byte b) {
        this.a = b;
        this.b = kbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kbb kbbVar = this.b;
        switch (b) {
            case 0:
                kbbVar.b();
                return;
            case 1:
                pm.h3(new ebb(kbbVar, (byte) 0));
                return;
            case 2:
                kbbVar.dismiss();
                return;
            default:
                pk9 pk9Var = kbbVar.L;
                if (pk9Var != null) {
                    pk9Var.a(null);
                    kbbVar.L = null;
                }
                kbbVar.dismiss();
                return;
        }
    }
}
