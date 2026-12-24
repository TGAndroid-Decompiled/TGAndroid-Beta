package defpackage;
public final class qv6 implements Runnable {
    public final byte a;
    public final sv6 b;
    public final int c;

    public qv6(sv6 sv6Var, int i, byte b) {
        this.a = b;
        this.b = sv6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sv6 sv6Var = this.b;
        switch (b) {
            case 0:
                try {
                    sv6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    sv6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    sv6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                try {
                    sv6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                    return;
                }
        }
    }
}
