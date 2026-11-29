package defpackage;
public final class e03 implements Runnable {
    public final byte a;
    public final ae1 b;
    public final d19 c;

    public e03(ae1 ae1Var, d19 d19Var, byte b) {
        this.a = b;
        this.b = ae1Var;
        this.c = d19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d19 d19Var = this.c;
        ae1 ae1Var = this.b;
        switch (b) {
            case 0:
                ae1Var.a(d19Var);
                return;
            default:
                ae1Var.a(d19Var);
                return;
        }
    }
}
