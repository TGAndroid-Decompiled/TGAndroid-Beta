package defpackage;
public final class b77 implements Runnable {
    public final byte a;
    public final k77 b;

    public b77(k77 k77Var, byte b) {
        this.a = b;
        this.b = k77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k77 k77Var = this.b;
        switch (b) {
            case 0:
                k77Var.e();
                return;
            case 1:
                k77.k(k77Var.q, true, true);
                return;
            default:
                k77Var.e();
                return;
        }
    }
}
