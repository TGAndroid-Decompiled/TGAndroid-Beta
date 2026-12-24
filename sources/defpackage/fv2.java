package defpackage;
public final class fv2 implements Runnable {
    public final byte a;
    public final i57 b;
    public final g47 c;

    public fv2(i57 i57Var, g47 g47Var, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = g47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g47 g47Var = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                if (!i57Var.i()) {
                    if (i57Var.x) {
                        if (!i57.j(g47Var)) {
                            if (i57Var.h(g47Var)) {
                                i57Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    i57Var.e.getClass();
                    return;
                }
                return;
            case 1:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 1, c77.X(new o67((byte) 8)));
                return;
            case 2:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 9, c77.X(new o67((byte) 13)));
                return;
            case 3:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 7, c77.X(new o67((byte) 10)));
                return;
            case 4:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 12, c77.X(new o67((byte) 12)));
                return;
            case 5:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 11, c77.X(new o67((byte) 9)));
                return;
            case 6:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 3, c77.X(new o67((byte) 14)));
                return;
            case 7:
                i57Var.g.S(g47Var, Integer.MIN_VALUE, 1, c77.X(new o67((byte) 8)));
                return;
            case 8:
                i57Var.g.Q(g47Var, Integer.MIN_VALUE);
                return;
            default:
                i57Var.g.Q(g47Var, Integer.MIN_VALUE);
                return;
        }
    }
}
