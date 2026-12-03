package defpackage;
public final class nu2 implements Runnable {
    public final byte a;
    public final w17 b;
    public final u07 c;

    public nu2(w17 w17Var, u07 u07Var, byte b) {
        this.a = b;
        this.b = w17Var;
        this.c = u07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u07 u07Var = this.c;
        w17 w17Var = this.b;
        switch (b) {
            case 0:
                if (!w17Var.i()) {
                    if (w17Var.x) {
                        if (!w17.j(u07Var)) {
                            if (w17Var.h(u07Var)) {
                                w17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    w17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 1, q37.X(new c37((byte) 7)));
                return;
            case 2:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 9, q37.X(new c37((byte) 12)));
                return;
            case 3:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 7, q37.X(new c37((byte) 9)));
                return;
            case 4:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 12, q37.X(new c37((byte) 11)));
                return;
            case 5:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 11, q37.X(new c37((byte) 8)));
                return;
            case 6:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 3, q37.X(new c37((byte) 13)));
                return;
            case 7:
                w17Var.g.S(u07Var, Integer.MIN_VALUE, 1, q37.X(new c37((byte) 7)));
                return;
            case 8:
                w17Var.g.Q(u07Var, Integer.MIN_VALUE);
                return;
            default:
                w17Var.g.Q(u07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
