package defpackage;
public final class nw2 implements Runnable {
    public final byte a;
    public final w97 b;
    public final v87 c;

    public nw2(w97 w97Var, v87 v87Var, byte b) {
        this.a = b;
        this.b = w97Var;
        this.c = v87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v87 v87Var = this.c;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                if (!w97Var.i()) {
                    if (w97Var.x) {
                        if (!w97.j(v87Var)) {
                            if (w97Var.h(v87Var)) {
                                w97Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    w97Var.e.getClass();
                    return;
                }
                return;
            case 1:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 1, pb7.X(new bb7((byte) 12)));
                return;
            case 2:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 9, pb7.X(new bb7((byte) 17)));
                return;
            case 3:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 7, pb7.X(new bb7((byte) 14)));
                return;
            case 4:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 12, pb7.X(new bb7((byte) 16)));
                return;
            case 5:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 11, pb7.X(new bb7((byte) 13)));
                return;
            case 6:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 3, pb7.X(new bb7((byte) 18)));
                return;
            case 7:
                w97Var.g.S(v87Var, Integer.MIN_VALUE, 1, pb7.X(new bb7((byte) 12)));
                return;
            case 8:
                w97Var.g.Q(v87Var, Integer.MIN_VALUE);
                return;
            default:
                w97Var.g.Q(v87Var, Integer.MIN_VALUE);
                return;
        }
    }
}
