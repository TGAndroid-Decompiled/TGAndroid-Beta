package defpackage;
public final class m43 implements Runnable {
    public final byte a;
    public final n43 b;
    public final iy4 c;

    public m43(n43 n43Var, iy4 iy4Var, byte b) {
        this.a = b;
        this.b = n43Var;
        this.c = iy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iy4 iy4Var = this.c;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.e().a(iy4Var);
                return;
            case 1:
                n43Var.e().a(iy4Var);
                return;
            default:
                n43Var.e().a(iy4Var);
                return;
        }
    }
}
