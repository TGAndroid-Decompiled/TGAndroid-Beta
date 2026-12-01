package defpackage;
public final class lr6 implements Runnable {
    public final byte a;
    public final nr6 b;
    public final int c;

    public lr6(nr6 nr6Var, int i, byte b) {
        this.a = b;
        this.b = nr6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nr6 nr6Var = this.b;
        switch (b) {
            case 0:
                try {
                    nr6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 1:
                try {
                    nr6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    nr6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            default:
                try {
                    nr6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    return;
                }
        }
    }
}
