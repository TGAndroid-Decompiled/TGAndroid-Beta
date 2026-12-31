package defpackage;
public final class f28 implements Runnable {
    public final byte a;
    public final sdb b;

    public f28(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                w28 w28Var = sdbVar.U1;
                if (w28Var != null) {
                    w28Var.D0();
                    return;
                }
                return;
            default:
                sdbVar.k2.t1.setVisibility(8);
                return;
        }
    }
}
