package defpackage;
public final class ut2 implements Runnable {
    public final byte a;
    public final b17 b;
    public final a07 c;

    public ut2(b17 b17Var, a07 a07Var, byte b) {
        this.a = b;
        this.b = b17Var;
        this.c = a07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a07 a07Var = this.c;
        b17 b17Var = this.b;
        switch (b) {
            case 0:
                if (!b17Var.i()) {
                    if (b17Var.x) {
                        if (!b17.j(a07Var)) {
                            if (b17Var.h(a07Var)) {
                                b17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    b17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 1, v27.X(new h27((byte) 7)));
                return;
            case 2:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 9, v27.X(new h27((byte) 12)));
                return;
            case 3:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 7, v27.X(new h27((byte) 9)));
                return;
            case 4:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 12, v27.X(new h27((byte) 11)));
                return;
            case 5:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 11, v27.X(new h27((byte) 8)));
                return;
            case 6:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 3, v27.X(new h27((byte) 13)));
                return;
            case 7:
                b17Var.g.S(a07Var, Integer.MIN_VALUE, 1, v27.X(new h27((byte) 7)));
                return;
            case 8:
                b17Var.g.Q(a07Var, Integer.MIN_VALUE);
                return;
            default:
                b17Var.g.Q(a07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
