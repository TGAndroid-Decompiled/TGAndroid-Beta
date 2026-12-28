package defpackage;
public final class t03 implements Runnable {
    public final byte a;
    public final pe1 b;
    public final wd1 c;

    public t03(pe1 pe1Var, wd1 wd1Var, byte b) {
        this.a = b;
        this.b = pe1Var;
        this.c = wd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd1 wd1Var = this.c;
        pe1 pe1Var = this.b;
        switch (b) {
            case 0:
                pe1Var.a(wd1Var);
                return;
            default:
                pe1Var.a(wd1Var);
                return;
        }
    }
}
