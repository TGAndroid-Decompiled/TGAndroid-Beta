package defpackage;
public final class mf7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final m74 c;

    public mf7(mj7 mj7Var, m74 m74Var, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = m74Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m74 m74Var = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                uo6 uo6Var = m74Var.c;
                int m = uo6Var.m();
                for (int i = 0; i < m; i++) {
                    mj7Var.getNotificationCenter().k(52, Long.valueOf(uo6Var.j(i)), uo6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                uo6 uo6Var2 = m74Var.c;
                int m2 = uo6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    mj7Var.getNotificationCenter().k(52, Long.valueOf(uo6Var2.j(i2)), uo6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                uo6 uo6Var3 = m74Var.c;
                if (!uo6Var3.i()) {
                    int m3 = uo6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        mj7Var.getNotificationCenter().k(1, Long.valueOf(uo6Var3.j(i3)), uo6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}
