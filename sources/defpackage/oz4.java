package defpackage;
public final class oz4 implements Runnable {
    public final byte a;
    public final xz4 b;

    public oz4(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                xz4Var.n.setVisibility(8);
                return;
            case 1:
                if (!xz4Var.B) {
                    xz4Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                xz4Var.b.presentFragment(new n2b());
                return;
            case 3:
                xz4Var.b.presentFragment(new zoe());
                return;
            case 4:
                if (!xz4Var.A) {
                    xz4Var.i.setVisibility(8);
                }
                ((uh9) xz4Var.f.b).B0();
                return;
            default:
                xz4Var.f();
                return;
        }
    }
}
