package defpackage;
public final class pc7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final o64 c;

    public pc7(yg7 yg7Var, o64 o64Var, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = o64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o64 o64Var = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = o64Var.c;
                int m = zl6Var.m();
                for (int i = 0; i < m; i++) {
                    yg7Var.getNotificationCenter().k(50, Long.valueOf(zl6Var.j(i)), zl6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                zl6 zl6Var2 = o64Var.c;
                int m2 = zl6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    yg7Var.getNotificationCenter().k(50, Long.valueOf(zl6Var2.j(i2)), zl6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                zl6 zl6Var3 = o64Var.c;
                if (!zl6Var3.i()) {
                    int m3 = zl6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        yg7Var.getNotificationCenter().k(1, Long.valueOf(zl6Var3.j(i3)), zl6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
