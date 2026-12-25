package defpackage;
public final class f17 implements Runnable {
    public final byte a;
    public final h17 b;
    public final int c;

    public f17(h17 h17Var, int i, byte b) {
        this.a = b;
        this.b = h17Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h17 h17Var = this.b;
        switch (b) {
            case 0:
                try {
                    h17Var.b.o(i);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    h17Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    h17Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    h17Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
            default:
                try {
                    h17Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                    return;
                }
        }
    }
}
