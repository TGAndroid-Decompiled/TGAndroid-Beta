package defpackage;
public final class hv2 implements Runnable {
    public final byte a;
    public final e47 b;
    public final b37 c;

    public hv2(e47 e47Var, b37 b37Var, byte b) {
        this.a = b;
        this.b = e47Var;
        this.c = b37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b37 b37Var = this.c;
        e47 e47Var = this.b;
        switch (b) {
            case 0:
                if (!e47Var.i()) {
                    if (e47Var.x) {
                        if (!e47.j(b37Var)) {
                            if (e47Var.h(b37Var)) {
                                e47Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    e47Var.e.getClass();
                    return;
                }
                return;
            case 1:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 1, x57.X(new j57((byte) 8)));
                return;
            case 2:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 9, x57.X(new j57((byte) 13)));
                return;
            case 3:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 7, x57.X(new j57((byte) 10)));
                return;
            case 4:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 12, x57.X(new j57((byte) 12)));
                return;
            case 5:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 11, x57.X(new j57((byte) 9)));
                return;
            case 6:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 3, x57.X(new j57((byte) 14)));
                return;
            case 7:
                e47Var.g.S(b37Var, Integer.MIN_VALUE, 1, x57.X(new j57((byte) 8)));
                return;
            case 8:
                e47Var.g.Q(b37Var, Integer.MIN_VALUE);
                return;
            default:
                e47Var.g.Q(b37Var, Integer.MIN_VALUE);
                return;
        }
    }
}
