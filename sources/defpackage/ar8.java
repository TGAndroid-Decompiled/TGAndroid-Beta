package defpackage;
public final class ar8 implements Runnable {
    public final byte a;
    public final dr8 b;

    public ar8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                dr8Var.a(true);
                return;
            default:
                dr8Var.d();
                return;
        }
    }
}
