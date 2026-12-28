package defpackage;
public final class ue7 implements Runnable {
    public final byte a;
    public final gj7 b;
    public final s74 c;

    public ue7(gj7 gj7Var, s74 s74Var, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = s74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s74 s74Var = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                xo6 xo6Var = s74Var.c;
                int m = xo6Var.m();
                for (int i = 0; i < m; i++) {
                    gj7Var.getNotificationCenter().k(52, Long.valueOf(xo6Var.j(i)), xo6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                xo6 xo6Var2 = s74Var.c;
                int m2 = xo6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    gj7Var.getNotificationCenter().k(52, Long.valueOf(xo6Var2.j(i2)), xo6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                xo6 xo6Var3 = s74Var.c;
                if (!xo6Var3.i()) {
                    int m3 = xo6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        gj7Var.getNotificationCenter().k(1, Long.valueOf(xo6Var3.j(i3)), xo6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
