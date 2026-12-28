package defpackage;
public final class dn3 implements Runnable {
    public final byte a;
    public final kn3 b;

    public dn3(kn3 kn3Var, byte b) {
        this.a = b;
        this.b = kn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kn3 kn3Var = this.b;
        switch (b) {
            case 0:
                for (ym3 ym3Var : kn3Var.V.i0) {
                    ((tb6) ym3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                kn3Var.K();
                return;
        }
    }
}
