package defpackage;
public final class nu7 implements Runnable {
    public final byte a;
    public final pu7 b;

    public nu7(pu7 pu7Var, byte b) {
        this.a = b;
        this.b = pu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pu7 pu7Var = this.b;
        switch (b) {
            case 0:
                pu7Var.A();
                return;
            case 1:
                pu7Var.a();
                return;
            default:
                pu7Var.p(true);
                return;
        }
    }
}
