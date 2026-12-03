package defpackage;
public final class gs6 implements Runnable {
    public final byte a;
    public final is6 b;
    public final int c;

    public gs6(is6 is6Var, int i, byte b) {
        this.a = b;
        this.b = is6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        is6 is6Var = this.b;
        switch (b) {
            case 0:
                try {
                    is6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 1:
                try {
                    is6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    is6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
            default:
                try {
                    is6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    ve4.g(e4, true);
                    return;
                }
        }
    }
}
