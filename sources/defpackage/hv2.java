package defpackage;
public final class hv2 implements Runnable {
    public final byte a;
    public final g47 b;
    public final d37 c;

    public hv2(g47 g47Var, d37 d37Var, byte b) {
        this.a = b;
        this.b = g47Var;
        this.c = d37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d37 d37Var = this.c;
        g47 g47Var = this.b;
        switch (b) {
            case 0:
                if (!g47Var.i()) {
                    if (g47Var.x) {
                        if (!g47.j(d37Var)) {
                            if (g47Var.h(d37Var)) {
                                g47Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    g47Var.e.getClass();
                    return;
                }
                return;
            case 1:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 1, z57.X(new l57((byte) 8)));
                return;
            case 2:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 9, z57.X(new l57((byte) 13)));
                return;
            case 3:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 7, z57.X(new l57((byte) 10)));
                return;
            case 4:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 12, z57.X(new l57((byte) 12)));
                return;
            case 5:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 11, z57.X(new l57((byte) 9)));
                return;
            case 6:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 3, z57.X(new l57((byte) 14)));
                return;
            case 7:
                g47Var.g.S(d37Var, Integer.MIN_VALUE, 1, z57.X(new l57((byte) 8)));
                return;
            case 8:
                g47Var.g.Q(d37Var, Integer.MIN_VALUE);
                return;
            default:
                g47Var.g.Q(d37Var, Integer.MIN_VALUE);
                return;
        }
    }
}
