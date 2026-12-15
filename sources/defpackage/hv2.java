package defpackage;
public final class hv2 implements Runnable {
    public final byte a;
    public final a47 b;
    public final x27 c;

    public hv2(a47 a47Var, x27 x27Var, byte b) {
        this.a = b;
        this.b = a47Var;
        this.c = x27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x27 x27Var = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 0:
                if (!a47Var.i()) {
                    if (a47Var.x) {
                        if (!a47.j(x27Var)) {
                            if (a47Var.h(x27Var)) {
                                a47Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    a47Var.e.getClass();
                    return;
                }
                return;
            case 1:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 1, t57.X(new f57((byte) 8)));
                return;
            case 2:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 9, t57.X(new f57((byte) 13)));
                return;
            case 3:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 7, t57.X(new f57((byte) 10)));
                return;
            case 4:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 12, t57.X(new f57((byte) 12)));
                return;
            case 5:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 11, t57.X(new f57((byte) 9)));
                return;
            case 6:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 3, t57.X(new f57((byte) 14)));
                return;
            case 7:
                a47Var.g.S(x27Var, Integer.MIN_VALUE, 1, t57.X(new f57((byte) 8)));
                return;
            case 8:
                a47Var.g.Q(x27Var, Integer.MIN_VALUE);
                return;
            default:
                a47Var.g.Q(x27Var, Integer.MIN_VALUE);
                return;
        }
    }
}
