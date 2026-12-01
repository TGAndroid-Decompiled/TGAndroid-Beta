package defpackage;
public final class mr6 implements Runnable {
    public final byte a;
    public final or6 b;
    public final int c;

    public mr6(or6 or6Var, int i, byte b) {
        this.a = b;
        this.b = or6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                try {
                    or6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                try {
                    or6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    or6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            default:
                try {
                    or6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    ae4.g(e4, true);
                    return;
                }
        }
    }
}
