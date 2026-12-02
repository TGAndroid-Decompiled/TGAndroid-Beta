package defpackage;
public final class qc7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final o64 c;

    public qc7(zg7 zg7Var, o64 o64Var, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = o64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o64 o64Var = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                am6 am6Var = o64Var.c;
                int m = am6Var.m();
                for (int i = 0; i < m; i++) {
                    zg7Var.getNotificationCenter().k(50, Long.valueOf(am6Var.j(i)), am6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                am6 am6Var2 = o64Var.c;
                int m2 = am6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    zg7Var.getNotificationCenter().k(50, Long.valueOf(am6Var2.j(i2)), am6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                am6 am6Var3 = o64Var.c;
                if (!am6Var3.i()) {
                    int m3 = am6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        zg7Var.getNotificationCenter().k(1, Long.valueOf(am6Var3.j(i3)), am6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
