package defpackage;
public final class ut2 implements Runnable {
    public final byte a;
    public final c17 b;
    public final b07 c;

    public ut2(c17 c17Var, b07 b07Var, byte b) {
        this.a = b;
        this.b = c17Var;
        this.c = b07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b07 b07Var = this.c;
        c17 c17Var = this.b;
        switch (b) {
            case 0:
                if (!c17Var.i()) {
                    if (c17Var.x) {
                        if (!c17.j(b07Var)) {
                            if (c17Var.h(b07Var)) {
                                c17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    c17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 1, w27.X(new i27((byte) 7)));
                return;
            case 2:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 9, w27.X(new i27((byte) 12)));
                return;
            case 3:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 7, w27.X(new i27((byte) 9)));
                return;
            case 4:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 12, w27.X(new i27((byte) 11)));
                return;
            case 5:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 11, w27.X(new i27((byte) 8)));
                return;
            case 6:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 3, w27.X(new i27((byte) 13)));
                return;
            case 7:
                c17Var.g.S(b07Var, Integer.MIN_VALUE, 1, w27.X(new i27((byte) 7)));
                return;
            case 8:
                c17Var.g.Q(b07Var, Integer.MIN_VALUE);
                return;
            default:
                c17Var.g.Q(b07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
