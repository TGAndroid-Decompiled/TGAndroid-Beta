package defpackage;
public final class pu6 implements Runnable {
    public final byte a;
    public final ru6 b;
    public final int c;

    public pu6(ru6 ru6Var, int i, byte b) {
        this.a = b;
        this.b = ru6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ru6 ru6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ru6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ru6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ru6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    ru6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    tg4.g(e4, true);
                    return;
                }
            default:
                try {
                    ru6Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
        }
    }
}
