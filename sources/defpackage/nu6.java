package defpackage;
public final class nu6 implements Runnable {
    public final byte a;
    public final pu6 b;
    public final int c;

    public nu6(pu6 pu6Var, int i, byte b) {
        this.a = b;
        this.b = pu6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pu6 pu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    pu6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    pu6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    pu6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
            default:
                try {
                    pu6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    cg4.g(e4, true);
                    return;
                }
        }
    }
}
