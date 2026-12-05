package defpackage;
public final class pd7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final o64 c;

    public pd7(kh7 kh7Var, o64 o64Var, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = o64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o64 o64Var = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                lm6 lm6Var = o64Var.c;
                int m = lm6Var.m();
                for (int i = 0; i < m; i++) {
                    kh7Var.getNotificationCenter().k(52, Long.valueOf(lm6Var.j(i)), lm6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                lm6 lm6Var2 = o64Var.c;
                int m2 = lm6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    kh7Var.getNotificationCenter().k(52, Long.valueOf(lm6Var2.j(i2)), lm6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                lm6 lm6Var3 = o64Var.c;
                if (!lm6Var3.i()) {
                    int m3 = lm6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        kh7Var.getNotificationCenter().k(1, Long.valueOf(lm6Var3.j(i3)), lm6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
