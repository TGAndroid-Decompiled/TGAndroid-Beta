package defpackage;
public final class kk3 implements Runnable {
    public final byte a;
    public final rk3 b;

    public kk3(rk3 rk3Var, byte b) {
        this.a = b;
        this.b = rk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                for (fk3 fk3Var : rk3Var.S.f0) {
                    ((e76) fk3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                rk3Var.K();
                return;
        }
    }
}
