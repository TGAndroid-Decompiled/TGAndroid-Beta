package defpackage;
public final class sd7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final s64 c;

    public sd7(qh7 qh7Var, s64 s64Var, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = s64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s64 s64Var = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qm6 qm6Var = s64Var.c;
                int m = qm6Var.m();
                for (int i = 0; i < m; i++) {
                    qh7Var.getNotificationCenter().k(52, Long.valueOf(qm6Var.j(i)), qm6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                qm6 qm6Var2 = s64Var.c;
                int m2 = qm6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    qh7Var.getNotificationCenter().k(52, Long.valueOf(qm6Var2.j(i2)), qm6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                qm6 qm6Var3 = s64Var.c;
                if (!qm6Var3.i()) {
                    int m3 = qm6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        qh7Var.getNotificationCenter().k(1, Long.valueOf(qm6Var3.j(i3)), qm6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
