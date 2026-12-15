package defpackage;
public final class sm3 implements Runnable {
    public final byte a;
    public final ym3 b;

    public sm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                for (nm3 nm3Var : ym3Var.S.f0) {
                    ((qb6) nm3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                ym3Var.K();
                return;
        }
    }
}
