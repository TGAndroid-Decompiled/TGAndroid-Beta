package defpackage;
public final class fq6 implements Runnable {
    public final byte a;
    public final hq6 b;
    public final int c;

    public fq6(hq6 hq6Var, int i, byte b) {
        this.a = b;
        this.b = hq6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hq6 hq6Var = this.b;
        switch (b) {
            case 0:
                try {
                    hq6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    hq6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    hq6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            default:
                try {
                    hq6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return;
                }
        }
    }
}
