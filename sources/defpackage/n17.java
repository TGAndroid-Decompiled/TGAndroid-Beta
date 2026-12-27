package defpackage;
public final class n17 implements Runnable {
    public final byte a;
    public final p17 b;
    public final int c;

    public n17(p17 p17Var, int i, byte b) {
        this.a = b;
        this.b = p17Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p17 p17Var = this.b;
        switch (b) {
            case 0:
                try {
                    p17Var.b.o(i);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    p17Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    p17Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 3:
                try {
                    p17Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            default:
                try {
                    p17Var.b.o(i);
                    return;
                } catch (Exception e5) {
                    mk4.g(e5, true);
                    return;
                }
        }
    }
}
