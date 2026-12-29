package defpackage;
public final class ad6 implements Runnable {
    public final byte a;
    public final dd6 b;

    public ad6(dd6 dd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                dd6Var.b();
                return;
            case 1:
                dd6Var.v(new wrf(), false);
                return;
            default:
                dd6Var.c();
                return;
        }
    }
}
