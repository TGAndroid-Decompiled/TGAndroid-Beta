package defpackage;
public final class mu6 implements Runnable {
    public final byte a;
    public final ou6 b;
    public final int c;

    public mu6(ou6 ou6Var, int i, byte b) {
        this.a = b;
        this.b = ou6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ou6 ou6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ou6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ou6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ou6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    return;
                }
            default:
                try {
                    ou6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    bg4.g(e4, true);
                    return;
                }
        }
    }
}
