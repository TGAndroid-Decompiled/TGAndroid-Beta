package defpackage;
public final class mu2 implements Runnable {
    public final byte a;
    public final u17 b;
    public final t07 c;

    public mu2(u17 u17Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = t07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                if (!u17Var.i()) {
                    if (u17Var.x) {
                        if (!u17.j(t07Var)) {
                            if (u17Var.h(t07Var)) {
                                u17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    u17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 1, o37.X(new a37((byte) 7)));
                return;
            case 2:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 9, o37.X(new a37((byte) 12)));
                return;
            case 3:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 7, o37.X(new a37((byte) 9)));
                return;
            case 4:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 12, o37.X(new a37((byte) 11)));
                return;
            case 5:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 11, o37.X(new a37((byte) 8)));
                return;
            case 6:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 3, o37.X(new a37((byte) 13)));
                return;
            case 7:
                u17Var.g.S(t07Var, Integer.MIN_VALUE, 1, o37.X(new a37((byte) 7)));
                return;
            case 8:
                u17Var.g.Q(t07Var, Integer.MIN_VALUE);
                return;
            default:
                u17Var.g.Q(t07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
