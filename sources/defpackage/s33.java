package defpackage;
public final class s33 implements Runnable {
    public final byte a;
    public final t33 b;
    public final mx4 c;

    public s33(t33 t33Var, mx4 mx4Var, byte b) {
        this.a = b;
        this.b = t33Var;
        this.c = mx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mx4 mx4Var = this.c;
        t33 t33Var = this.b;
        switch (b) {
            case 0:
                t33Var.e().a(mx4Var);
                return;
            case 1:
                t33Var.e().a(mx4Var);
                return;
            default:
                t33Var.e().a(mx4Var);
                return;
        }
    }
}
