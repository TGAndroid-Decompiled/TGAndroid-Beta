package defpackage;
public final class bc7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final t54 c;

    public bc7(gg7 gg7Var, t54 t54Var, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = t54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t54 t54Var = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = (bm6) t54Var.d;
                int m = bm6Var.m();
                for (int i = 0; i < m; i++) {
                    gg7Var.getNotificationCenter().k(52, Long.valueOf(bm6Var.j(i)), bm6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                bm6 bm6Var2 = (bm6) t54Var.d;
                int m2 = bm6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    gg7Var.getNotificationCenter().k(52, Long.valueOf(bm6Var2.j(i2)), bm6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                bm6 bm6Var3 = (bm6) t54Var.d;
                if (!bm6Var3.i()) {
                    int m3 = bm6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        gg7Var.getNotificationCenter().k(1, Long.valueOf(bm6Var3.j(i3)), bm6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
