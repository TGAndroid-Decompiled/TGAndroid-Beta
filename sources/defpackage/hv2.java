package defpackage;
public final class hv2 implements Runnable {
    public final byte a;
    public final d47 b;
    public final a37 c;

    public hv2(d47 d47Var, a37 a37Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = a37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a37 a37Var = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                if (!d47Var.i()) {
                    if (d47Var.x) {
                        if (!d47.j(a37Var)) {
                            if (d47Var.h(a37Var)) {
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
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 1, w57.X(new i57((byte) 8)));
                return;
            case 2:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 9, w57.X(new i57((byte) 13)));
                return;
            case 3:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 7, w57.X(new i57((byte) 10)));
                return;
            case 4:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 12, w57.X(new i57((byte) 12)));
                return;
            case 5:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 11, w57.X(new i57((byte) 9)));
                return;
            case 6:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 3, w57.X(new i57((byte) 14)));
                return;
            case 7:
                d47Var.g.S(a37Var, Integer.MIN_VALUE, 1, w57.X(new i57((byte) 8)));
                return;
            case 8:
                d47Var.g.Q(a37Var, Integer.MIN_VALUE);
                return;
            default:
                d47Var.g.Q(a37Var, Integer.MIN_VALUE);
                return;
        }
    }
}
