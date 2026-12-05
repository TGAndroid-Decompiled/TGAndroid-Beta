package defpackage;
public final class nu2 implements Runnable {
    public final byte a;
    public final g27 b;
    public final f17 c;

    public nu2(g27 g27Var, f17 f17Var, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = f17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f17 f17Var = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                if (!g27Var.i()) {
                    if (g27Var.x) {
                        if (!g27.j(f17Var)) {
                            if (g27Var.h(f17Var)) {
                                g27Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    g27Var.e.getClass();
                    return;
                }
                return;
            case 1:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 1, a47.X(new m37((byte) 7)));
                return;
            case 2:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 9, a47.X(new m37((byte) 12)));
                return;
            case 3:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 7, a47.X(new m37((byte) 9)));
                return;
            case 4:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 12, a47.X(new m37((byte) 11)));
                return;
            case 5:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 11, a47.X(new m37((byte) 8)));
                return;
            case 6:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 3, a47.X(new m37((byte) 13)));
                return;
            case 7:
                g27Var.g.S(f17Var, Integer.MIN_VALUE, 1, a47.X(new m37((byte) 7)));
                return;
            case 8:
                g27Var.g.Q(f17Var, Integer.MIN_VALUE);
                return;
            default:
                g27Var.g.Q(f17Var, Integer.MIN_VALUE);
                return;
        }
    }
}
