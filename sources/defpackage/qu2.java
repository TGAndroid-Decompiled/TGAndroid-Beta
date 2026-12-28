package defpackage;
public final class qu2 implements Runnable {
    public final byte a;
    public final d47 b;
    public final c37 c;

    public qu2(d47 d47Var, c37 c37Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = c37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c37 c37Var = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (!d47Var.i()) {
                    if (d47Var.x) {
                        if (!d47.j(c37Var)) {
                            if (d47Var.h(c37Var)) {
                                d47Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    d47Var.e.getClass();
                    return;
                }
                return;
            case 1:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 1, x57.X(new j57((byte) 12)));
                return;
            case 2:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 9, x57.X(new j57((byte) 17)));
                return;
            case 3:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 7, x57.X(new j57((byte) 14)));
                return;
            case 4:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 12, x57.X(new j57((byte) 16)));
                return;
            case 5:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 11, x57.X(new j57((byte) 13)));
                return;
            case 6:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 3, x57.X(new j57((byte) 18)));
                return;
            case 7:
                d47Var.g.S(c37Var, Integer.MIN_VALUE, 1, x57.X(new j57((byte) 12)));
                return;
            case 8:
                d47Var.g.Q(c37Var, Integer.MIN_VALUE);
                return;
            default:
                d47Var.g.Q(c37Var, Integer.MIN_VALUE);
                return;
        }
    }
}
