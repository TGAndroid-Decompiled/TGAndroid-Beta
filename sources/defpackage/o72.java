package defpackage;
public final class o72 implements Runnable {
    public final byte a;
    public final ju3 b;

    public o72(ju3 ju3Var, byte b) {
        this.a = b;
        this.b = ju3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ju3 ju3Var = this.b;
        switch (b) {
            case 0:
                iu3 iu3Var = ju3Var.d;
                iu3Var.requestFocus();
                gl.F3(iu3Var);
                return;
            default:
                gl.u1(ju3Var.d);
                return;
        }
    }
}
