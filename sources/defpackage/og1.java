package defpackage;
public final class og1 implements Runnable {
    public final byte a;
    public final pg1 b;

    public og1(pg1 pg1Var, byte b) {
        this.a = b;
        this.b = pg1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pg1 pg1Var = this.b;
        switch (b) {
            case 0:
                e61 e61Var = pg1Var.a;
                if (e61Var != null) {
                    e61Var.d.requestFocus();
                    cm.H3(pg1Var.a.d);
                    return;
                }
                return;
            default:
                pg1Var.g0();
                return;
        }
    }
}
