package defpackage;
public final class qc6 implements Runnable {
    public final byte a;
    public final uc6 b;

    public qc6(uc6 uc6Var, byte b) {
        this.a = b;
        this.b = uc6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uc6 uc6Var = this.b;
        switch (b) {
            case 0:
                uc6Var.b();
                return;
            case 1:
                uc6Var.v(new i1d(), false);
                return;
            default:
                uc6Var.c();
                return;
        }
    }
}
