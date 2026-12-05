package defpackage;
public final class m43 implements Runnable {
    public final byte a;
    public final n43 b;
    public final qy4 c;

    public m43(n43 n43Var, qy4 qy4Var, byte b) {
        this.a = b;
        this.b = n43Var;
        this.c = qy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy4 qy4Var = this.c;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.e().a(qy4Var);
                return;
            case 1:
                n43Var.e().a(qy4Var);
                return;
            default:
                n43Var.e().a(qy4Var);
                return;
        }
    }
}
