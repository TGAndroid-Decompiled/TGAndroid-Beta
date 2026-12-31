package defpackage;
public final class gz2 implements Runnable {
    public final byte a;
    public final be1 b;
    public final n39 c;

    public gz2(be1 be1Var, n39 n39Var, byte b) {
        this.a = b;
        this.b = be1Var;
        this.c = n39Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n39 n39Var = this.c;
        be1 be1Var = this.b;
        switch (b) {
            case 0:
                be1Var.a(n39Var);
                return;
            default:
                be1Var.a(n39Var);
                return;
        }
    }
}
