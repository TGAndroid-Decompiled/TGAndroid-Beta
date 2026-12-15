package defpackage;
public final class ku6 implements Runnable {
    public final byte a;
    public final mu6 b;
    public final int c;

    public ku6(mu6 mu6Var, int i, byte b) {
        this.a = b;
        this.b = mu6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mu6 mu6Var = this.b;
        switch (b) {
            case 0:
                try {
                    mu6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    mu6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    mu6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                try {
                    mu6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
        }
    }
}
