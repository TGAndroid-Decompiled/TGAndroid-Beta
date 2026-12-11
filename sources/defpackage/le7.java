package defpackage;
public final class le7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final u64 c;

    public le7(li7 li7Var, u64 u64Var, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = u64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u64 u64Var = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                vn6 vn6Var = u64Var.c;
                int m = vn6Var.m();
                for (int i = 0; i < m; i++) {
                    li7Var.getNotificationCenter().k(52, Long.valueOf(vn6Var.j(i)), vn6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                vn6 vn6Var2 = u64Var.c;
                int m2 = vn6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    li7Var.getNotificationCenter().k(52, Long.valueOf(vn6Var2.j(i2)), vn6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                vn6 vn6Var3 = u64Var.c;
                if (!vn6Var3.i()) {
                    int m3 = vn6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        li7Var.getNotificationCenter().k(1, Long.valueOf(vn6Var3.j(i3)), vn6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
