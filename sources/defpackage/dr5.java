package defpackage;
public final class dr5 implements Runnable {
    public final byte a;
    public final er5 b;

    public dr5(er5 er5Var, byte b) {
        this.a = b;
        this.b = er5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        er5 er5Var = this.b;
        switch (b) {
            case 0:
                er5Var.e.Q(true);
                return;
            default:
                er5Var.e.Q(true);
                return;
        }
    }
}
