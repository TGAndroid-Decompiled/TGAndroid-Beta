package defpackage;
public final class vu2 implements Runnable {
    public final byte a;
    public final e37 b;
    public final d27 c;

    public vu2(e37 e37Var, d27 d27Var, byte b) {
        this.a = b;
        this.b = e37Var;
        this.c = d27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d27 d27Var = this.c;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                if (!e37Var.i()) {
                    if (e37Var.x) {
                        if (!e37.j(d27Var)) {
                            if (e37Var.h(d27Var)) {
                                e37Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    e37Var.e.getClass();
                    return;
                }
                return;
            case 1:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 1, y47.X(new k47((byte) 7)));
                return;
            case 2:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 9, y47.X(new k47((byte) 12)));
                return;
            case 3:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 7, y47.X(new k47((byte) 9)));
                return;
            case 4:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 12, y47.X(new k47((byte) 11)));
                return;
            case 5:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 11, y47.X(new k47((byte) 8)));
                return;
            case 6:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 3, y47.X(new k47((byte) 13)));
                return;
            case 7:
                e37Var.g.S(d27Var, Integer.MIN_VALUE, 1, y47.X(new k47((byte) 7)));
                return;
            case 8:
                e37Var.g.Q(d27Var, Integer.MIN_VALUE);
                return;
            default:
                e37Var.g.Q(d27Var, Integer.MIN_VALUE);
                return;
        }
    }
}
