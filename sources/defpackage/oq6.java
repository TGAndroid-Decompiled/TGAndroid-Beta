package defpackage;
public final class oq6 implements Runnable {
    public final byte a;
    public final qq6 b;
    public final int c;

    public oq6(qq6 qq6Var, int i, byte b) {
        this.a = b;
        this.b = qq6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qq6 qq6Var = this.b;
        switch (b) {
            case 0:
                try {
                    qq6Var.b.n(i);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 1:
                try {
                    qq6Var.b.n(i);
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    qq6Var.b.n(i);
                    return;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
            default:
                try {
                    qq6Var.b.n(i);
                    return;
                } catch (Exception e4) {
                    ed4.g(e4, true);
                    return;
                }
        }
    }
}
