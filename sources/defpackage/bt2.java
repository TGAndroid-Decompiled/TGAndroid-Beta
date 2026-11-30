package defpackage;
public final class bt2 implements Runnable {
    public final byte a;
    public final d07 b;
    public final cz6 c;

    public bt2(d07 d07Var, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = d07Var;
        this.c = cz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.c;
        d07 d07Var = this.b;
        switch (b) {
            case 0:
                if (!d07Var.i()) {
                    if (d07Var.x) {
                        if (!d07.j(cz6Var)) {
                            if (d07Var.h(cz6Var)) {
                                d07Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    d07Var.e.getClass();
                    return;
                }
                return;
            case 1:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 1, x17.X(new j17((byte) 7)));
                return;
            case 2:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 9, x17.X(new j17((byte) 12)));
                return;
            case 3:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 7, x17.X(new j17((byte) 9)));
                return;
            case 4:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 12, x17.X(new j17((byte) 11)));
                return;
            case 5:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 11, x17.X(new j17((byte) 8)));
                return;
            case 6:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 3, x17.X(new j17((byte) 13)));
                return;
            case 7:
                d07Var.g.S(cz6Var, Integer.MIN_VALUE, 1, x17.X(new j17((byte) 7)));
                return;
            case 8:
                d07Var.g.Q(cz6Var, Integer.MIN_VALUE);
                return;
            default:
                d07Var.g.Q(cz6Var, Integer.MIN_VALUE);
                return;
        }
    }
}
