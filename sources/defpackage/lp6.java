package defpackage;
public final class lp6 implements Runnable {
    public final byte a;
    public final np6 b;
    public final int c;

    public lp6(np6 np6Var, int i, byte b) {
        this.a = b;
        this.b = np6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        np6 np6Var = this.b;
        switch (b) {
            case 0:
                try {
                    np6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                try {
                    np6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    np6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
            default:
                try {
                    np6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    yc4.g(e4, true);
                    return;
                }
        }
    }
}
