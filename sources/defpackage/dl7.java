package defpackage;
public final class dl7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final ha4 c;

    public dl7(ep7 ep7Var, ha4 ha4Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = ha4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ha4 ha4Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                cu6 cu6Var = ha4Var.c;
                int m = cu6Var.m();
                for (int i = 0; i < m; i++) {
                    ep7Var.getNotificationCenter().k(52, Long.valueOf(cu6Var.j(i)), cu6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                cu6 cu6Var2 = ha4Var.c;
                int m2 = cu6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ep7Var.getNotificationCenter().k(52, Long.valueOf(cu6Var2.j(i2)), cu6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                cu6 cu6Var3 = ha4Var.c;
                if (!cu6Var3.i()) {
                    int m3 = cu6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ep7Var.getNotificationCenter().k(1, Long.valueOf(cu6Var3.j(i3)), cu6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
