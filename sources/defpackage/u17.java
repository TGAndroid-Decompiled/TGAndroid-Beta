package defpackage;
public final class u17 implements Runnable {
    public final byte a;
    public final w17 b;
    public final int c;

    public u17(w17 w17Var, int i, byte b) {
        this.a = b;
        this.b = w17Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        w17 w17Var = this.b;
        switch (b) {
            case 0:
                try {
                    w17Var.b.o(i);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    w17Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    w17Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    w17Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            default:
                try {
                    w17Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    tk4.g(e5, true);
                    return;
                }
        }
    }
}
