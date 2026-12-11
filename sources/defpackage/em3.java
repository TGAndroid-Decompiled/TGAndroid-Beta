package defpackage;
public final class em3 implements Runnable {
    public final byte a;
    public final lm3 b;

    public em3(lm3 lm3Var, byte b) {
        this.a = b;
        this.b = lm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lm3 lm3Var = this.b;
        switch (b) {
            case 0:
                for (zl3 zl3Var : lm3Var.S.f0) {
                    ((pa6) zl3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                lm3Var.K();
                return;
        }
    }
}
