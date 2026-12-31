package defpackage;
public final class bt2 implements Runnable {
    public final byte a;
    public final n17 b;
    public final l07 c;

    public bt2(n17 n17Var, l07 l07Var, byte b) {
        this.a = b;
        this.b = n17Var;
        this.c = l07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l07 l07Var = this.c;
        n17 n17Var = this.b;
        switch (b) {
            case 0:
                if (!n17Var.i()) {
                    if (n17Var.x) {
                        if (!n17.j(l07Var)) {
                            if (n17Var.h(l07Var)) {
                                n17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    n17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 1, i37.X(new u27((byte) 12)));
                return;
            case 2:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 9, i37.X(new u27((byte) 17)));
                return;
            case 3:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 7, i37.X(new u27((byte) 14)));
                return;
            case 4:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 12, i37.X(new u27((byte) 16)));
                return;
            case 5:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 11, i37.X(new u27((byte) 13)));
                return;
            case 6:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 3, i37.X(new u27((byte) 18)));
                return;
            case 7:
                n17Var.g.S(l07Var, Integer.MIN_VALUE, 1, i37.X(new u27((byte) 12)));
                return;
            case 8:
                n17Var.g.Q(l07Var, Integer.MIN_VALUE);
                return;
            default:
                n17Var.g.Q(l07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
