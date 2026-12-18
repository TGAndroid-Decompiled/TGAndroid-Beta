package defpackage;
public final class j07 implements Runnable {
    public final byte a;
    public final l07 b;
    public final int c;

    public j07(l07 l07Var, int i, byte b) {
        this.a = b;
        this.b = l07Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        l07 l07Var = this.b;
        switch (b) {
            case 0:
                try {
                    l07Var.b.o(i);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                try {
                    l07Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    l07Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    l07Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
            default:
                try {
                    l07Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    pj4.g(e5, true);
                    return;
                }
        }
    }
}
