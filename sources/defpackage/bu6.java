package defpackage;
public final class bu6 implements Runnable {
    public final byte a;
    public final du6 b;
    public final int c;

    public bu6(du6 du6Var, int i, byte b) {
        this.a = b;
        this.b = du6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        du6 du6Var = this.b;
        switch (b) {
            case 0:
                try {
                    du6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    du6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    du6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            default:
                try {
                    du6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return;
                }
        }
    }
}
