package defpackage;
public final class qs6 implements Runnable {
    public final byte a;
    public final ss6 b;
    public final int c;

    public qs6(ss6 ss6Var, int i, byte b) {
        this.a = b;
        this.b = ss6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ss6 ss6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ss6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ss6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ss6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
            default:
                try {
                    ss6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    ef4.g(e4, true);
                    return;
                }
        }
    }
}
