package defpackage;
public final class bk4 implements Runnable {
    public final byte a;
    public final ck4 b;

    public bk4(ck4 ck4Var, byte b) {
        this.a = b;
        this.b = ck4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ck4 ck4Var = this.b;
        switch (b) {
            case 0:
                ck4Var.d();
                return;
            case 1:
                ck4Var.a();
                return;
            default:
                ck4Var.b(ck4Var.H);
                return;
        }
    }
}
