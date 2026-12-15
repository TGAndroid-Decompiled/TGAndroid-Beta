package defpackage;
public final class of7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final m74 c;

    public of7(oj7 oj7Var, m74 m74Var, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = m74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m74 m74Var = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                wo6 wo6Var = m74Var.c;
                int m = wo6Var.m();
                for (int i = 0; i < m; i++) {
                    oj7Var.getNotificationCenter().k(52, Long.valueOf(wo6Var.j(i)), wo6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                wo6 wo6Var2 = m74Var.c;
                int m2 = wo6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    oj7Var.getNotificationCenter().k(52, Long.valueOf(wo6Var2.j(i2)), wo6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                wo6 wo6Var3 = m74Var.c;
                if (!wo6Var3.i()) {
                    int m3 = wo6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        oj7Var.getNotificationCenter().k(1, Long.valueOf(wo6Var3.j(i3)), wo6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
