package defpackage;
public final class vo1 implements Runnable {
    public final byte a;
    public final uz5 b;

    public vo1(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.s();
                return;
            case 1:
                uz5Var.s();
                return;
            case 2:
                uz5Var.s();
                return;
            case 3:
                nz5 nz5Var = uz5Var.m;
                if (nz5Var != null) {
                    am.w1(nz5Var.getContentView());
                    return;
                }
                return;
            case 4:
                nz5 nz5Var2 = uz5Var.m;
                if (nz5Var2 != null) {
                    am.w1(nz5Var2.getContentView());
                    return;
                }
                return;
            case 5:
                nz5 nz5Var3 = uz5Var.m;
                if (nz5Var3 != null) {
                    am.w1(nz5Var3.getContentView());
                    return;
                }
                return;
            case 6:
                uz5Var.s();
                return;
            case 7:
                uz5Var.s();
                return;
            default:
                uz5Var.v();
                return;
        }
    }
}
