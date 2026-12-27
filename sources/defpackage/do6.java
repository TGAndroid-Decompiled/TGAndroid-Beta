package defpackage;
public final class do6 implements Runnable {
    public final byte a;
    public final c56 b;
    public final mo6 c;

    public do6(c56 c56Var, mo6 mo6Var, byte b) {
        this.a = b;
        this.b = c56Var;
        this.c = mo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo6 mo6Var = this.c;
        c56 c56Var = this.b;
        switch (b) {
            case 0:
                c56Var.run();
                mo6Var.a();
                return;
            default:
                c56Var.run();
                mo6Var.a();
                return;
        }
    }
}
